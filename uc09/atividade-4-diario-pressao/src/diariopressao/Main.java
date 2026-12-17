package diariopressao;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Metal respeita as cores explícitas e mantém os controles consistentes.
            try { UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel"); }
            catch (Exception ex) { /* mantém o tema disponível */ }
            UIManager.put("OptionPane.messageFont", new java.awt.Font("Dialog", java.awt.Font.PLAIN, 18));
            UIManager.put("OptionPane.buttonFont", new java.awt.Font("Dialog", java.awt.Font.BOLD, 18));
            JFrame janela = new JFrame("Diário de pressão arterial");
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            PainelDiario painel = new PainelDiario(ArquivoMedicoes.padrao(), Mensagens.swing());
            janela.setContentPane(painel);
            janela.getRootPane().setDefaultButton(painel.btnSalvar);
            janela.pack();
            janela.setMinimumSize(new Dimension(850, 620));
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
            painel.txtData.requestFocusInWindow();
        });
    }
}
