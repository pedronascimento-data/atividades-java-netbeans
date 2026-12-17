package diariopressao;

import java.awt.Component;
import javax.swing.JOptionPane;

@FunctionalInterface
public interface Mensagens {
    void erro(Component pai, String mensagem);

    static Mensagens swing() {
        return (pai, mensagem) -> JOptionPane.showMessageDialog(pai, mensagem,
                "Atenção", JOptionPane.WARNING_MESSAGE);
    }
}
