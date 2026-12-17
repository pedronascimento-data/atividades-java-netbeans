package diariopressao;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;

/** Tela única do diário de pressão, com controles grandes e navegação acessível. */
public final class PainelDiario extends JPanel {
    private static final Font FONTE = new Font("Dialog", Font.PLAIN, 20);
    private static final Color FUNDO = new Color(242, 247, 248);
    private static final Color TEXTO = new Color(25, 50, 57);
    private static final Color VERDE = new Color(18, 100, 85);
    private final ArquivoMedicoes arquivo;
    private final Mensagens mensagens;

    final JTextField txtData = campo("Data da medição", "Informe a data no formato DD/MM/AAAA.");
    final JTextField txtHora = campo("Hora da medição", "Informe a hora no formato HH:MM de 24 horas.");
    final JTextField txtSistolica = campo("Pressão sistólica", "Digite a pressão sistólica em mmHg, em número inteiro.");
    final JTextField txtDiastolica = campo("Pressão diastólica", "Digite a pressão diastólica em mmHg, em número inteiro.");
    final JCheckBox chkEstresse = new JCheckBox("Estou em situação de estresse");
    final JButton btnSalvar = new JButton("Salvar medição");
    final JLabel lblData = rotulo("Data (DD/MM/AAAA):", txtData, KeyEvent.VK_D);
    final JLabel lblHora = rotulo("Hora (HH:MM):", txtHora, KeyEvent.VK_H);
    final JLabel lblSistolica = rotulo("Pressão sistólica (mmHg):", txtSistolica, KeyEvent.VK_P);
    final JLabel lblDiastolica = rotulo("Pressão diastólica (mmHg):", txtDiastolica, KeyEvent.VK_I);
    final ModeloHistorico modelo = new ModeloHistorico();
    final JTable tabela = new JTable(modelo);
    final JLabel lblHistorico = rotulo("Histórico de medições", tabela, KeyEvent.VK_M);
    final JLabel lblStatus = new JLabel(" ");
    final OrdemFoco ordem;

    public PainelDiario(ArquivoMedicoes arquivo, Mensagens mensagens) {
        super(new BorderLayout(0, 16));
        this.arquivo = arquivo;
        this.mensagens = mensagens;
        setBackground(FUNDO);
        setBorder(new EmptyBorder(20, 26, 20, 26));
        setPreferredSize(new Dimension(940, 650));

        JPanel superior = new JPanel(new BorderLayout(0, 10));
        superior.setOpaque(false);
        JLabel titulo = texto("Diário de pressão arterial", 29, true);
        acessivel(titulo, "Diário de pressão arterial", "Tela de registro e histórico de medições.");
        superior.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(Color.WHITE);
        formulario.setBorder(new EmptyBorder(12, 16, 12, 16));
        par(formulario, 0, 0, lblData, txtData);
        par(formulario, 0, 1, lblHora, txtHora);
        par(formulario, 2, 0, lblSistolica, txtSistolica);
        par(formulario, 2, 1, lblDiastolica, txtDiastolica);
        chkEstresse.setFont(FONTE);
        chkEstresse.setForeground(TEXTO);
        chkEstresse.setOpaque(false);
        chkEstresse.setMnemonic(KeyEvent.VK_E);
        acessivel(chkEstresse, "Situação de estresse", "Marque se estava em situação de estresse no momento da medição.");
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 4;
        c.anchor = GridBagConstraints.LINE_START;
        c.insets = new Insets(8, 0, 6, 0);
        formulario.add(chkEstresse, c);
        superior.add(formulario, BorderLayout.CENTER);

        btnSalvar.setFont(FONTE.deriveFont(Font.BOLD));
        btnSalvar.setMnemonic(KeyEvent.VK_S);
        btnSalvar.setBackground(VERDE);
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setOpaque(true);
        btnSalvar.setPreferredSize(new Dimension(230, 48));
        acessivel(btnSalvar, "Salvar medição", "Grava a medição no arquivo CSV. Atalhos Alt+S ou Ctrl+S.");
        btnSalvar.addActionListener(e -> salvar());
        GridBagConstraints salvar = new GridBagConstraints();
        salvar.gridx = 1; salvar.gridy = 4;
        salvar.anchor = GridBagConstraints.LINE_END;
        salvar.insets = new Insets(8, 0, 6, 0);
        formulario.add(btnSalvar, salvar);
        add(superior, BorderLayout.NORTH);

        JPanel historico = new JPanel(new BorderLayout(0, 8));
        historico.setOpaque(false);
        lblHistorico.setFont(FONTE.deriveFont(Font.BOLD, 22));
        historico.add(lblHistorico, BorderLayout.NORTH);
        tabela.setFont(FONTE.deriveFont(19f));
        tabela.setRowHeight(35);
        tabela.setForeground(TEXTO);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setSelectionBackground(new Color(200, 234, 225));
        tabela.setSelectionForeground(TEXTO);
        tabela.setFillsViewportHeight(true);
        tabela.getTableHeader().setFont(FONTE.deriveFont(Font.BOLD, 17f));
        tabela.getTableHeader().setPreferredSize(new Dimension(0, 38));
        tabela.getTableHeader().setReorderingAllowed(false);
        acessivel(tabela.getTableHeader(), "Cabeçalhos do histórico", "Data, hora, valores de pressão e estresse.");
        tabela.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        int[] larguras = {170, 110, 210, 220, 135};
        DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
        centro.setHorizontalAlignment(JLabel.CENTER);
        for (int i=0; i<larguras.length; i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
            tabela.getColumnModel().getColumn(i).setCellRenderer(centro);
        }
        acessivel(tabela, "Histórico de medições", "Tabela somente para leitura. Use as setas para navegar pelas medições.");
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setColumnHeaderView(tabela.getTableHeader());
        scroll.setBorder(BorderFactory.createLineBorder(new Color(167, 192, 194)));
        scroll.getViewport().setBackground(Color.WHITE);
        acessivel(scroll, "Área do histórico", "Role para consultar todas as medições registradas.");
        historico.add(scroll, BorderLayout.CENTER);
        add(historico, BorderLayout.CENTER);

        JPanel rodape = new JPanel(new BorderLayout(0, 4));
        rodape.setOpaque(false);
        lblStatus.setFont(FONTE.deriveFont(Font.BOLD, 18f));
        lblStatus.setForeground(VERDE);
        acessivel(lblStatus, "Situação da gravação", "Mensagem de confirmação ou estado do histórico.");
        rodape.add(lblStatus, BorderLayout.NORTH);
        JTextArea caminho = new JTextArea("Arquivo para levar à consulta: " + arquivo.getArquivo());
        caminho.setEditable(false); caminho.setFocusable(false);
        caminho.setLineWrap(true); caminho.setWrapStyleWord(true);
        caminho.setFont(FONTE.deriveFont(15f)); caminho.setForeground(TEXTO);
        caminho.setOpaque(false); caminho.setRows(2);
        acessivel(caminho, "Local do arquivo de histórico", "Caminho do arquivo CSV no computador.");
        rodape.add(caminho, BorderLayout.CENTER);
        add(rodape, BorderLayout.SOUTH);

        ordem = new OrdemFoco(List.of(txtData, txtHora, txtSistolica, txtDiastolica,
                chkEstresse, btnSalvar, tabela));
        setFocusCycleRoot(true);
        setFocusTraversalPolicy(ordem);
        // Permite sair da JTable com Tab e Shift+Tab, em vez de ficar preso nas células.
        tabela.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_TAB, 0), "proximoControle");
        tabela.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_TAB, InputEvent.SHIFT_DOWN_MASK), "controleAnterior");
        tabela.getActionMap().put("proximoControle", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { tabela.transferFocus(); }
        });
        tabela.getActionMap().put("controleAnterior", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { tabela.transferFocusBackward(); }
        });
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK), "salvar");
        getActionMap().put("salvar", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { salvar(); }
        });

        txtData.setText(LocalDate.now().format(Medicao.DATA));
        txtHora.setText(LocalTime.now().format(Medicao.HORA));
        carregarHistorico();
    }

    private static JLabel texto(String s, int tamanho, boolean negrito) {
        JLabel l = new JLabel(s);
        l.setFont(FONTE.deriveFont(negrito ? Font.BOLD : Font.PLAIN, (float)tamanho));
        l.setForeground(TEXTO);
        return l;
    }

    static void acessivel(JComponent c, String nome, String descricao) {
        c.getAccessibleContext().setAccessibleName(nome);
        c.getAccessibleContext().setAccessibleDescription(descricao);
        c.setToolTipText(descricao);
    }

    private static JTextField campo(String nome, String descricao) {
        JTextField c = new JTextField(18);
        c.setFont(FONTE);
        c.setPreferredSize(new Dimension(280, 40));
        acessivel(c, nome, descricao);
        return c;
    }

    private static JLabel rotulo(String s, JComponent campo, int mnemonic) {
        JLabel l = texto(s, 20, false);
        l.setLabelFor(campo);
        l.setDisplayedMnemonic(mnemonic);
        acessivel(l, s, "Identifica o campo " + s);
        return l;
    }

    private void par(JPanel p, int linha, int coluna, JLabel l, JTextField campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = coluna; c.gridy = linha;
        c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.LINE_START;
        c.insets = new Insets(4, coluna == 0 ? 0 : 10, 3, coluna == 0 ? 10 : 0);
        p.add(l, c);
        c.gridy++;
        c.insets = new Insets(0, coluna == 0 ? 0 : 10, 8, coluna == 0 ? 10 : 0);
        p.add(campo, c);
    }

    private void carregarHistorico() {
        try {
            modelo.atualizar(arquivo.carregar());
            lblStatus.setText(modelo.getRowCount() + " medição(ões) no histórico.");
        } catch (IOException | SecurityException ex) {
            lblStatus.setText("Não foi possível carregar o histórico.");
            mensagens.erro(this, "Não foi possível abrir o histórico. Confira o arquivo e as permissões.");
        }
    }

    private void salvar() {
        try {
            Medicao m = Validacao.criar(txtData.getText(), txtHora.getText(),
                    txtSistolica.getText(), txtDiastolica.getText(), chkEstresse.isSelected());
            modelo.atualizar(arquivo.salvar(m));
            lblStatus.setText("Medição salva! Total: " + modelo.getRowCount() + ".");
            txtSistolica.setText("");
            txtDiastolica.setText("");
            chkEstresse.setSelected(false);
            txtSistolica.requestFocusInWindow();
        } catch (IllegalArgumentException ex) {
            mensagens.erro(this, ex.getMessage());
            lblStatus.setText("Confira os dados antes de salvar.");
        } catch (IOException | SecurityException ex) {
            mensagens.erro(this, "Não foi possível salvar. Verifique o arquivo, as permissões e o espaço disponível.");
            lblStatus.setText("Medição não salva. Os campos foram mantidos.");
        }
    }
}
