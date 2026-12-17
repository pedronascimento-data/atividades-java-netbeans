package nutrisoft;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Ponto de entrada da aplicação. */
public final class Main {
    private Main() { }

    public static void configurarAparencia() {
        // Nimbus está disponível no Java SE; em caso de falha, usa o padrão.
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ex) {
            // O tema padrão continua funcionando.
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            configurarAparencia();
            JFrame janela = new JFrame("NutriSoft");
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setContentPane(new TelaInicial());
            janela.pack();
            janela.setResizable(false);
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
        });
    }
}
