package br.com.agendanutricional;

import java.awt.Component;
import javax.swing.JOptionPane;

/** Separa os diálogos reais para permitir testes de eventos sem abrir janelas. */
public interface Mensagens {
    void erro(Component pai, String mensagem);
    boolean confirmar(Component pai, String mensagem);

    static Mensagens swing() {
        return new Mensagens() {
            @Override public void erro(Component pai, String mensagem) {
                JOptionPane.showMessageDialog(pai, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
            }
            @Override public boolean confirmar(Component pai, String mensagem) {
                return JOptionPane.showConfirmDialog(pai, mensagem, "Confirmar exclusão",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
            }
        };
    }
}
