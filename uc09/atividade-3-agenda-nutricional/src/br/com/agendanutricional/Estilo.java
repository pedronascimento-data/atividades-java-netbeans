package br.com.agendanutricional;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/** Pequena padronização visual, sem bibliotecas externas. */
final class Estilo {
    static final Color FUNDO = new Color(246, 248, 250);
    static final Color TEXTO = new Color(30, 47, 57);
    static final Color VERDE = new Color(21, 106, 92);
    static final Color BORDA = new Color(211, 220, 225);
    private Estilo() { }

    static void configurarPainel(JPanel painel) {
        painel.setBackground(FUNDO);
        painel.setBorder(new EmptyBorder(22, 26, 22, 26));
    }

    static JLabel titulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 23f));
        label.setForeground(TEXTO);
        return label;
    }

    static JLabel subtitulo(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(new Color(80, 99, 109));
        return label;
    }

    static JButton botao(String texto, boolean principal) {
        JButton botao = principal ? new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Color cor = getModel().isPressed() ? VERDE.darker() : VERDE;
                g.setColor(cor);
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        } : new JButton(texto);
        botao.setPreferredSize(new Dimension(Math.max(134, botao.getPreferredSize().width + 24), 36));
        if (principal) {
            botao.setBackground(VERDE);
            botao.setForeground(Color.WHITE);
            botao.setOpaque(false);
            botao.setContentAreaFilled(false);
            botao.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(VERDE), new EmptyBorder(5, 12, 5, 12)));
        }
        return botao;
    }

    static JTextField campo(String nome, String dica) {
        JTextField campo = new JTextField(22);
        campo.setName(nome);
        campo.setToolTipText(dica);
        campo.setPreferredSize(new Dimension(250, 31));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA), new EmptyBorder(5, 8, 5, 8)));
        return campo;
    }
}
