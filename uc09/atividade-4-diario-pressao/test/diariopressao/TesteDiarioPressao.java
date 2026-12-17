package diariopressao;

import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.TableModel;

/** Exercita regras, persistência, acessibilidade e eventos Swing em modo headless. */
public final class TesteDiarioPressao {
    private static int total;

    public static void main(String[] args) throws Exception {
        testarValidacoes();
        Path pasta = Files.createTempDirectory("teste-diario-");
        try {
            testarArquivo(pasta);
            SwingUtilities.invokeAndWait(() -> {
                try {
                    testarInterface(pasta, args.length > 0 ? Path.of(args[0]) : null);
                } catch (Exception ex) { throw new RuntimeException(ex); }
            });
        } finally {
            try (var caminhos = Files.walk(pasta)) {
                for (Path p : caminhos.sorted(java.util.Comparator.reverseOrder()).toList()) Files.deleteIfExists(p);
            }
        }
        System.out.println("RESULTADO: " + total + " verificações aprovadas.");
    }

    private static void ok(boolean condicao, String nome) {
        if (!condicao) throw new AssertionError(nome);
        total++;
        System.out.println("OK - " + nome);
    }

    private static void invalido(Runnable leitura, String nome) {
        try {
            leitura.run();
            throw new AssertionError("Deveria rejeitar: " + nome);
        } catch (IllegalArgumentException ex) {
            ok(true, nome);
        }
    }

    private static void testarValidacoes() {
        Medicao m = Validacao.criar("29/02/2028", "08:30", "120", "80", true);
        ok(m.data().equals(LocalDate.of(2028,2,29)), "data bissexta");
        ok(m.hora().equals(LocalTime.of(8,30)), "hora válida");
        ok(m.sistolica()==120 && m.diastolica()==80 && m.estresse(), "pressões e estresse");
        for (String d : List.of("", "31/02/2026", "29/02/2027", "1/2/2026", "2026-12-16", "01/01/0000")) {
            invalido(() -> Validacao.lerData(d), "rejeita data inválida: " + d);
        }
        for (String h : List.of("", "24:00", "12:60", "8:30", "08h30", "abc")) {
            invalido(() -> Validacao.lerHora(h), "rejeita hora inválida: " + h);
        }
        for (String p : List.of("", "0", "-5", "12,5", "12.5", "abc", "2147483648")) {
            invalido(() -> Validacao.lerPressao(p,"pressão"), "rejeita pressão inválida: " + p);
        }
        ok(Validacao.lerHora("00:00").equals(LocalTime.MIDNIGHT), "meia-noite válida");
        ok(Validacao.lerHora("23:59").equals(LocalTime.of(23,59)), "último minuto do dia válido");
        ok(Validacao.lerCsv(m.paraCsv()).equals(m), "serialização CSV e leitura equivalentes");
        invalido(() -> Validacao.lerCsv("linha;incompleta"), "rejeita linha CSV inválida");
    }

    private static void testarArquivo(Path pasta) throws IOException {
        Path caminho = pasta.resolve("historico/medicoes.csv");
        ArquivoMedicoes arq = new ArquivoMedicoes(caminho);
        ok(arq.carregar().isEmpty(), "primeira abertura sem arquivo inicia vazia");
        Medicao m1 = Validacao.criar("16/12/2026","08:00","120","80",false);
        Medicao m2 = Validacao.criar("16/12/2026","18:30","127","83",true);
        ok(arq.salvar(m1).size()==1 && Files.exists(caminho), "primeira gravação cria o CSV");
        ok(arq.salvar(m2).size()==2, "segunda gravação preserva o histórico");
        ok(new ArquivoMedicoes(caminho).carregar().equals(List.of(m1,m2)), "nova instância recarrega registros");
        List<String> linhas = Files.readAllLines(caminho, StandardCharsets.UTF_8);
        ok(linhas.size()==3 && linhas.get(0).equals(ArquivoMedicoes.CABECALHO), "um único cabeçalho CSV");
        ok(linhas.get(1).endsWith(";Não") && linhas.get(2).endsWith(";Sim"), "estresse salvo em UTF-8");
        Path ruim = pasta.resolve("corrompido.csv");
        String original = ArquivoMedicoes.CABECALHO + "\ntexto inválido\n";
        Files.writeString(ruim, original, StandardCharsets.UTF_8);
        ArquivoMedicoes corrompido = new ArquivoMedicoes(ruim);
        try {
            corrompido.salvar(m1);
            throw new AssertionError("Arquivo corrompido não pode ser sobrescrito");
        } catch (IOException ex) {
            ok(Files.readString(ruim).equals(original), "falha de leitura preserva arquivo existente");
        }
    }

    private static void testarInterface(Path pasta, Path imagem) throws IOException {
        AtomicReference<String> erro = new AtomicReference<>();
        Mensagens msg = (pai, texto) -> erro.set(texto);
        Path arq = pasta.resolve("interface/medicoes.csv");
        PainelDiario p = new PainelDiario(new ArquivoMedicoes(arq), msg);
        ok(p.modelo.getRowCount()==0, "JTable inicia vazia");
        ok(p.lblData.getLabelFor()==p.txtData && p.lblHora.getLabelFor()==p.txtHora
                && p.lblSistolica.getLabelFor()==p.txtSistolica && p.lblDiastolica.getLabelFor()==p.txtDiastolica
                && p.lblHistorico.getLabelFor()==p.tabela, "todos os rótulos associados aos controles");
        List<JComponent> componentes = List.of(p.lblData,p.lblHora,p.lblSistolica,p.lblDiastolica,
                p.lblHistorico,p.txtData,p.txtHora,p.txtSistolica,p.txtDiastolica,p.chkEstresse,p.btnSalvar,p.tabela);
        for (JComponent c : componentes) {
            ok(c.getToolTipText()!=null && !c.getToolTipText().isBlank()
                    && c.getAccessibleContext().getAccessibleDescription()!=null
                    && !c.getAccessibleContext().getAccessibleDescription().isBlank()
                    && c.getAccessibleContext().getAccessibleName()!=null,
                    "acessibilidade e tooltip: " + c.getAccessibleContext().getAccessibleName());
        }
        ok(p.txtData.getFont().getSize()>=20 && p.btnSalvar.getFont().getSize()>=20
                && p.tabela.getFont().getSize()>=18, "fontes ampliadas");
        List<Component> foco = List.of(p.txtData,p.txtHora,p.txtSistolica,p.txtDiastolica,p.chkEstresse,p.btnSalvar,p.tabela);
        java.util.Set<Integer> atalhos = new java.util.HashSet<>(List.of(p.lblData.getDisplayedMnemonic(),
                p.lblHora.getDisplayedMnemonic(),p.lblSistolica.getDisplayedMnemonic(),p.lblDiastolica.getDisplayedMnemonic(),
                p.lblHistorico.getDisplayedMnemonic(),p.chkEstresse.getMnemonic(),p.btnSalvar.getMnemonic()));
        ok(atalhos.size()==7 && !atalhos.contains(0), "sete atalhos Alt sem conflito");
        ok(p.ordem.getDefaultComponent(p)==p.txtData, "foco inicial na data");
        for (int i=0; i<foco.size(); i++) {
            ok(p.ordem.getComponentAfter(p,foco.get(i))==foco.get((i+1)%foco.size()), "ordem Tab " + i);
            ok(p.ordem.getComponentBefore(p,foco.get(i))==foco.get(Math.floorMod(i-1,foco.size())), "ordem Shift+Tab " + i);
        }
        ok("proximoControle".equals(p.tabela.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
                .get(KeyStroke.getKeyStroke(KeyEvent.VK_TAB,0))), "Tab sai da tabela");
        preencher(p,"");
        p.btnSalvar.doClick();
        ok(erro.get()!=null && p.modelo.getRowCount()==0 && Files.notExists(arq), "campo vazio não grava e mostra aviso");
        preencher(p,"120");
        p.btnSalvar.doClick();
        ok(p.modelo.getRowCount()==1 && Files.exists(arq), "botão Salvar grava e atualiza a tabela");
        ok("Sim".equals(p.modelo.getValueAt(0,4)), "situação de estresse na tabela");
        ok(p.lblStatus.getText().contains("Medição salva"), "confirmação de gravação");
        ok(p.txtSistolica.getText().isEmpty(), "limpa os valores de pressão após salvar");
        preencher(p,"125");
        p.chkEstresse.setSelected(false);
        Object acao = p.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .get(KeyStroke.getKeyStroke(KeyEvent.VK_S,InputEvent.CTRL_DOWN_MASK));
        ok("salvar".equals(acao), "Ctrl+S mapeado");
        p.getActionMap().get(acao).actionPerformed(new ActionEvent(p,0,"teste"));
        ok(p.modelo.getRowCount()==2, "atalho Ctrl+S grava nova medição");
        PainelDiario reaberto = new PainelDiario(new ArquivoMedicoes(arq),msg);
        ok(reaberto.modelo.getRowCount()==2
                && "Não".equals(reaberto.modelo.getValueAt(1,4)), "histórico exibido automaticamente na reabertura");
        TableModel modelo = reaberto.tabela.getModel();
        ok(!modelo.isCellEditable(0,0), "histórico não permite edição acidental");
        Path ruim = pasta.resolve("invalido");
        Files.writeString(ruim,"conteúdo inválido");
        erro.set(null);
        PainelDiario falha = new PainelDiario(new ArquivoMedicoes(ruim),msg);
        ok(erro.get()!=null && falha.lblStatus.getText().contains("Não foi possível"), "falha de leitura é amigável");
        preencher(falha,"130");
        erro.set(null);
        falha.btnSalvar.doClick();
        ok(erro.get()!=null && falha.txtSistolica.getText().equals("130")
                && falha.modelo.getRowCount()==0, "falha de gravação mantém os campos e mostra aviso");
        ok(Files.readString(ruim).equals("conteúdo inválido"), "falha não apaga arquivo");
        preencher(reaberto,"122");
        reaberto.chkEstresse.setSelected(false);
        reaberto.setSize(reaberto.getPreferredSize());
        layout(reaberto);
        if (imagem!=null) {
            Files.createDirectories(imagem.getParent());
            BufferedImage img = new BufferedImage(reaberto.getWidth(),reaberto.getHeight(),BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();
            reaberto.printAll(g);
            g.dispose();
            ImageIO.write(img,"png",imagem.toFile());
        }
    }

    private static void preencher(PainelDiario p, String sistolica) {
        p.txtData.setText("16/12/2026"); p.txtHora.setText("08:30");
        p.txtSistolica.setText(sistolica); p.txtDiastolica.setText("80");
        p.chkEstresse.setSelected(true);
    }

    private static void layout(Container c) {
        c.doLayout();
        for (Component filho : c.getComponents()) if (filho instanceof Container p) layout(p);
    }
}
