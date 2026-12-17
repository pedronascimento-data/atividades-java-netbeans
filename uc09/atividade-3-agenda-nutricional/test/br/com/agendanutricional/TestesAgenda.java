package br.com.agendanutricional;

import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public final class TestesAgenda {
    private static int total;

    private static class MensagensTeste implements Mensagens {
        String ultimoErro;
        boolean confirmar = true;
        int erros;
        @Override public void erro(Component pai, String mensagem) {
            ultimoErro = mensagem;
            erros++;
        }
        @Override public boolean confirmar(Component pai, String mensagem) {
            return confirmar;
        }
    }

    public static void main(String[] args) throws Exception {
        testarValidacoes();
        SwingUtilities.invokeAndWait(() -> testarEventos(args));
        System.out.println("RESULTADO: " + total + " verificações aprovadas.");
    }

    private static void ok(boolean condicao, String teste) {
        if (!condicao) throw new AssertionError(teste);
        total++;
        System.out.println("OK - " + teste);
    }

    private static void invalido(Runnable operacao, String teste) {
        try {
            operacao.run();
            throw new AssertionError("Deveria rejeitar: " + teste);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            ok(true, teste);
        }
    }

    private static Consulta criar(String nome, String cpf, String tel, String idade, String data) {
        return ValidacaoConsulta.criar(nome, cpf, tel, idade, data, true);
    }

    private static void testarValidacoes() {
        Consulta c = criar("  Ana Teste  ", "12345678901", "77912345678", "25", "29/02/2028");
        ok(c.getNome().equals("Ana Teste"), "nome sem espaços externos");
        ok(c.getCpf().equals("123.456.789-01"), "CPF numérico normalizado");
        ok(c.getTelefone().equals("(77) 91234-5678"), "celular numérico normalizado");
        ok(c.getData().equals(LocalDate.of(2028, 2, 29)), "data válida em ano bissexto");
        ok(c.getIdade() == 25 && c.isPacienteExistente(), "idade e situação de paciente");
        Consulta fixo = criar("Beto", "123.456.789-01", "(77) 1234-5678", "", "01/01/2027");
        ok(fixo.getIdade() == null && fixo.getTelefone().equals("(77) 1234-5678"),
                "idade opcional, CPF formatado e telefone fixo aceitos");
        invalido(() -> criar(" ", "12345678901", "77912345678", "20", "01/01/2027"), "nome obrigatório");
        invalido(() -> criar("Ana", "", "77912345678", "20", "01/01/2027"), "CPF obrigatório");
        invalido(() -> criar("Ana", "12345678901", "", "20", "01/01/2027"), "telefone obrigatório");
        invalido(() -> criar("Ana", "12345678901", "77912345678", "20", ""), "data obrigatória");
        for (String cpf : new String[]{"123", "abc.456.789-01", "123-456.789.01", "123456789012"}) {
            invalido(() -> criar("Ana", cpf, "77912345678", "20", "01/01/2027"), "CPF inválido: " + cpf);
        }
        for (String tel : new String[]{"1234", "(7a) 91234-5678", "779123456789", "77 91234-5678"}) {
            invalido(() -> criar("Ana", "12345678901", tel, "20", "01/01/2027"), "telefone inválido: " + tel);
        }
        for (String data : new String[]{"2027-01-01", "31/02/2027", "29/02/2027", "1/1/2027", "01/13/2027", "01/01/0000"}) {
            invalido(() -> criar("Ana", "12345678901", "77912345678", "20", data), "data inválida: " + data);
        }
        for (String idade : new String[]{"-1", "131", "2.5", "abc", "99999999999999"}) {
            invalido(() -> criar("Ana", "12345678901", "77912345678", idade, "01/01/2027"), "idade inválida: " + idade);
        }
        invalido(() -> c.finalizar("   "), "observação obrigatória no modelo");
        c.finalizar("Anotações de teste.");
        ok(c.isRealizada() && c.getObservacoes().equals("Anotações de teste."), "finalização salva estado e observações");
        invalido(() -> c.finalizar("outra"), "impede finalizar novamente");
    }

    private static void testarEventos(String[] args) {
        RepositorioConsulta repo = new RepositorioConsulta();
        MensagensTeste mensagens = new MensagensTeste();
        AtomicReference<PainelCadastro> cadastro = new AtomicReference<>();
        AtomicReference<PainelDetalhes> detalhes = new AtomicReference<>();
        AtomicInteger fechamentos = new AtomicInteger();
        PainelPrincipal principal = new PainelPrincipal(repo, mensagens,
                atualizar -> cadastro.set(new PainelCadastro(repo, mensagens,
                        () -> { atualizar.run(); fechamentos.incrementAndGet(); },
                        fechamentos::incrementAndGet)),
                (consulta, atualizar) -> detalhes.set(new PainelDetalhes(consulta, repo, mensagens,
                        () -> { atualizar.run(); fechamentos.incrementAndGet(); },
                        fechamentos::incrementAndGet)));

        ok(principal.tabela.getRowCount() == 0, "tabela inicia vazia");
        principal.excluir.doClick();
        ok(mensagens.erros == 1, "exclusão sem seleção gera aviso");
        principal.finalizar.doClick();
        ok(mensagens.erros == 2, "finalização sem seleção gera aviso");

        principal.nova.doClick();
        PainelCadastro form = cadastro.get();
        ok(form != null, "evento Nova consulta abre fluxo de cadastro");
        form.cadastrar.doClick();
        ok(repo.listar().isEmpty() && mensagens.erros == 3, "formulário vazio não cadastra");
        preencher(form, "Ana Teste", "25", "02/01/2027");
        if (args.length > 0) render(form, Path.of(args[0], "cadastro.png"));
        form.cadastrar.doClick();
        ok(repo.listar().size() == 1 && principal.tabela.getRowCount() == 1,
                "botão Cadastrar inclui e atualiza a tabela");
        ok(fechamentos.get() == 1, "cadastro válido solicita fechamento");
        ok(principal.modelo.getValueAt(0, 5).equals("Sim") &&
                principal.modelo.getValueAt(0, 6).equals("Não"), "tabela indica paciente existente e consulta pendente");
        ok(!principal.modelo.isCellEditable(0, 0), "tabela não permite edição indevida");

        principal.nova.doClick();
        preencher(cadastro.get(), "Zeca Teste", "40", "01/02/2027");
        cadastro.get().cadastrar.doClick();
        ok(principal.tabela.getRowCount() == 2, "segundo cadastro atualiza a tabela");
        principal.nova.doClick();
        cadastro.get().cancelar.doClick();
        ok(repo.listar().size() == 2 && fechamentos.get() == 3, "cancelamento sem gravar");

        principal.tabela.getRowSorter().toggleSortOrder(0);
        principal.tabela.getRowSorter().toggleSortOrder(0);
        principal.tabela.setRowSelectionInterval(0, 0);
        principal.finalizar.doClick();
        PainelDetalhes detalhe = detalhes.get();
        ok(detalhe != null && !detalhe.realizada.isSelected() && !detalhe.realizada.isEnabled(),
                "detalhes pendentes com checkbox desmarcada e bloqueada");
        ok(detalhe.finalizar.isVisible(), "botão visível somente em consulta pendente");
        detalhe.observacoes.setText("   ");
        detalhe.finalizar.doClick();
        ok(mensagens.erros == 4 && !repo.listar().get(1).isRealizada(), "observações em branco impedem finalização");
        detalhe.observacoes.setText("Observação clínica fictícia para teste.");
        if (args.length > 0) render(detalhe, Path.of(args[0], "detalhes.png"));
        detalhe.finalizar.doClick();
        ok(repo.listar().get(1).isRealizada() && !repo.listar().get(0).isRealizada(),
                "finaliza exclusivamente a consulta selecionada após ordenar");
        ok(principal.modelo.getValueAt(1, 6).equals("Sim"), "tabela atualiza o status imediatamente");
        ok(fechamentos.get() == 4, "finalização solicita fechamento");
        ok(repo.listar().get(1).getObservacoes().equals("Observação clínica fictícia para teste."),
                "texto da consulta salvo em memória");
        int linhaZeca = principal.tabela.convertRowIndexToView(1);
        principal.tabela.setRowSelectionInterval(linhaZeca, linhaZeca);
        principal.finalizar.doClick();
        ok(detalhes.get().realizada.isSelected() && !detalhes.get().realizada.isEnabled(),
                "consulta realizada reabre com checkbox marcada e bloqueada");
        ok(!detalhes.get().finalizar.isVisible() && !detalhes.get().observacoes.isEditable(),
                "consulta realizada não pode ser finalizada novamente");
        ok(detalhes.get().observacoes.getText().equals("Observação clínica fictícia para teste."),
                "consulta realizada exibe observações salvas");

        if (args.length > 0) {
            render(detalhes.get(), Path.of(args[0], "realizada.png"));
            render(principal, Path.of(args[0], "principal.png"));
        }

        mensagens.confirmar = false;
        principal.excluir.doClick();
        ok(repo.listar().size() == 2, "exclusão cancelada preserva registro");
        mensagens.confirmar = true;
        principal.excluir.doClick();
        ok(repo.listar().size() == 1 && principal.tabela.getRowCount() == 1 &&
                repo.listar().get(0).getNome().equals("Ana Teste"), "exclusão remove seleção correta e atualiza tabela");
        ok(new RepositorioConsulta().listar().isEmpty(), "novo repositório inicia vazio (sem persistência)");
    }

    private static void preencher(PainelCadastro form, String nome, String idade, String data) {
        form.nome.setText(nome);
        form.cpf.setText("123.456.789-01");
        form.telefone.setText("(77) 91234-5678");
        form.idade.setText(idade);
        form.data.setText(data);
        form.paciente.setSelected(true);
    }

    // Renderização opcional de componentes em imagem, sem precisar de servidor gráfico.
    private static void render(JPanel painel, Path arquivo) {
        try {
            Files.createDirectories(arquivo.getParent());
            painel.setSize(painel.getPreferredSize());
            organizar(painel);
            BufferedImage img = new BufferedImage(painel.getWidth(), painel.getHeight(), BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();
            painel.printAll(g);
            g.dispose();
            ImageIO.write(img, "png", arquivo.toFile());
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    private static void organizar(Container container) {
        container.doLayout();
        for (Component c : container.getComponents()) {
            if (c instanceof Container filho) organizar(filho);
        }
    }
}
