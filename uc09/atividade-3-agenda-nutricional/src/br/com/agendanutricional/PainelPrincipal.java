package br.com.agendanutricional;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;

/** Tela inicial: lista e operações de consulta. */
public class PainelPrincipal extends JPanel {
    private final RepositorioConsulta repositorio;
    private final Mensagens mensagens;
    final ModeloTabelaConsulta modelo = new ModeloTabelaConsulta();
    final JTable tabela = new JTable(modelo);
    final JButton nova = Estilo.botao("Nova consulta", true);
    final JButton excluir = Estilo.botao("Excluir consulta", false);
    final JButton finalizar = Estilo.botao("Finalizar consulta", false);
    private final JLabel resumo = Estilo.subtitulo("");

    public PainelPrincipal(RepositorioConsulta repositorio, Mensagens mensagens,
                           Consumer<Runnable> abrirCadastro,
                           BiConsumer<Consulta, Runnable> abrirDetalhes) {
        super(new BorderLayout(0, 18));
        this.repositorio = repositorio;
        this.mensagens = mensagens;
        Estilo.configurarPainel(this);
        setPreferredSize(new Dimension(1010, 520));

        JPanel cabecalho = new JPanel(new BorderLayout(0, 7));
        cabecalho.setOpaque(false);
        cabecalho.add(Estilo.titulo("Agenda nutricional"), BorderLayout.NORTH);
        cabecalho.add(resumo, BorderLayout.SOUTH);
        add(cabecalho, BorderLayout.NORTH);

        tabela.setName("tabelaConsultas");
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setFillsViewportHeight(true);
        tabela.setRowHeight(30);
        tabela.setAutoCreateRowSorter(true);
        tabela.setGridColor(new Color(229, 234, 237));
        tabela.setShowVerticalLines(false);
        tabela.setForeground(Estilo.TEXTO);
        tabela.setSelectionBackground(new Color(218, 238, 232));
        tabela.setSelectionForeground(Estilo.TEXTO);
        tabela.getTableHeader().setFont(tabela.getFont().deriveFont(Font.BOLD));
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.getTableHeader().setPreferredSize(new Dimension(0, 33));
        int[] larguras = {200, 125, 148, 60, 125, 145, 110};
        for (int i = 0; i < larguras.length; i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }

        DefaultTableCellRenderer centralizado = new DefaultTableCellRenderer();
        centralizado.setHorizontalAlignment(JLabel.CENTER);
        for (int coluna : new int[]{3, 5, 6}) {
            tabela.getColumnModel().getColumn(coluna).setCellRenderer(centralizado);
        }
        DefaultTableCellRenderer dataRenderer = new DefaultTableCellRenderer() {
            @Override protected void setValue(Object valor) {
                setText(valor instanceof LocalDate d ? d.format(ValidacaoConsulta.FORMATO_DATA) : "");
            }
        };
        dataRenderer.setHorizontalAlignment(JLabel.CENTER);
        tabela.getColumnModel().getColumn(4).setCellRenderer(dataRenderer);
        JScrollPane rolagem = new JScrollPane(tabela);
        rolagem.setColumnHeaderView(tabela.getTableHeader());
        rolagem.setBorder(BorderFactory.createLineBorder(Estilo.BORDA));
        rolagem.getViewport().setBackground(Color.WHITE);
        add(rolagem, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        acoes.setOpaque(false);
        acoes.add(nova);
        acoes.add(excluir);
        acoes.add(finalizar);
        add(acoes, BorderLayout.SOUTH);

        nova.addActionListener(e -> abrirCadastro.accept(this::atualizarTabela));
        excluir.addActionListener(e -> excluirSelecionada());
        finalizar.addActionListener(e -> {
            try {
                abrirDetalhes.accept(selecionada(), this::atualizarTabela);
            } catch (IllegalArgumentException ex) {
                mensagens.erro(this, ex.getMessage());
            }
        });
        atualizarTabela();
    }

    public void atualizarTabela() {
        modelo.atualizar(repositorio.listar());
        int total = modelo.getRowCount();
        resumo.setText(total == 1 ? "1 consulta cadastrada" : total + " consultas cadastradas");
    }

    private Consulta selecionada() {
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            throw new IllegalArgumentException("Selecione uma consulta na tabela.");
        }
        return modelo.getConsulta(tabela.convertRowIndexToModel(linha));
    }

    private void excluirSelecionada() {
        try {
            Consulta consulta = selecionada();
            if (mensagens.confirmar(this, "Deseja excluir a consulta de " + consulta.getNome() + "?")) {
                repositorio.excluir(consulta);
                atualizarTabela();
            }
        } catch (IllegalArgumentException ex) {
            mensagens.erro(this, ex.getMessage());
        }
    }
}
