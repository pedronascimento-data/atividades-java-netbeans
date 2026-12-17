package loja;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * MVP de uma loja: interface gráfica criada inteiramente por código.
 */
public class Main {

    public static void main(String[] args) {
        // As janelas Swing devem ser criadas na thread de eventos.
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                // Se o tema do sistema falhar, mantém o tema padrão do Swing.
            }
            criarJanela();
        });
    }

    private static void criarJanela() {
        JFrame janela = new JFrame("Loja - Cálculo de venda");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel rotulo = new JLabel("Informe o valor da venda (R$):");
        JTextField campoValor = new JTextField(22);
        JButton botao = new JButton("Calcular total");

        JPanel painel = new JPanel(new BorderLayout(8, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        painel.add(rotulo, BorderLayout.NORTH);
        painel.add(campoValor, BorderLayout.CENTER);

        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        painelBotao.add(botao);
        painel.add(painelBotao, BorderLayout.SOUTH);

        // O evento do botão executa a validação e o cálculo da venda.
        botao.addActionListener(evento -> calcularVenda(janela, campoValor));
        janela.getRootPane().setDefaultButton(botao);

        janela.setContentPane(painel);
        janela.pack();
        janela.setResizable(false);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
        campoValor.requestFocusInWindow();
    }

    private static void calcularVenda(JFrame janela, JTextField campoValor) {
        BigDecimal valor;

        // Impede que entradas vazias, texto ou valores inválidos gerem erros.
        try {
            valor = CalculadoraVenda.lerValorVenda(campoValor.getText());
        } catch (IllegalArgumentException ex) {
            mostrarErro(janela, ex.getMessage());
            campoValor.requestFocusInWindow();
            campoValor.selectAll();
            return;
        }

        BigDecimal percentual = BigDecimal.ZERO;

        // O desconto somente é solicitado em vendas acima de R$ 500,00.
        if (CalculadoraVenda.permiteDesconto(valor)) {
            while (true) {
                String entrada = JOptionPane.showInputDialog(janela,
                        "Venda acima de R$ 500,00.\n"
                        + "Informe o percentual de desconto (0 a 100):",
                        "Desconto", JOptionPane.QUESTION_MESSAGE);

                // Cancelar ou fechar o diálogo retorna à janela principal.
                if (entrada == null) {
                    return;
                }

                try {
                    percentual = CalculadoraVenda.lerPercentual(entrada);
                    break;
                } catch (IllegalArgumentException ex) {
                    mostrarErro(janela, ex.getMessage());
                }
            }
        }

        BigDecimal total = CalculadoraVenda.calcularTotal(valor, percentual);
        BigDecimal desconto = valor.subtract(total);
        NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

        String mensagem = "Valor da venda: " + moeda.format(valor)
                + "\nDesconto: " + moeda.format(desconto)
                + "\nValor total: " + moeda.format(total);

        JOptionPane.showMessageDialog(janela, mensagem,
                "Resultado da venda", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void mostrarErro(JFrame janela, String mensagem) {
        JOptionPane.showMessageDialog(janela, mensagem,
                "Valor inválido", JOptionPane.WARNING_MESSAGE);
    }
}
