package nutrisoft;

/** Formulário Swing editável na aba Design do NetBeans. */
public class TelaInicial extends javax.swing.JPanel {

    public TelaInicial() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblMarca = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        btnIMC = new javax.swing.JButton();
        btnGasto = new javax.swing.JButton();
        btnRecomendacoes = new javax.swing.JButton();
        lblRodape = new javax.swing.JLabel();

        this.setBackground(new java.awt.Color(242, 246, 245));
        this.setOpaque(true);

        lblMarca.setText("NutriSoft");
        lblMarca.setFont(new java.awt.Font("Dialog", 1, 32));
        lblMarca.setForeground(new java.awt.Color(29, 57, 52));
        lblMarca.setHorizontalAlignment(0);

        lblSubtitulo.setText("Calculadoras nutricionais");
        lblSubtitulo.setFont(new java.awt.Font("Dialog", 0, 15));
        lblSubtitulo.setForeground(new java.awt.Color(83, 107, 101));
        lblSubtitulo.setHorizontalAlignment(0);

        btnIMC.setText("IMC");
        btnIMC.setFont(new java.awt.Font("Dialog", 1, 16));
        btnIMC.setBackground(new java.awt.Color(22, 116, 93));
        btnIMC.setForeground(new java.awt.Color(255, 255, 255));
        btnIMC.setFocusPainted(false);
        btnIMC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIMCActionPerformed(evt);
            }
        });

        btnGasto.setText("Gasto Calórico");
        btnGasto.setFont(new java.awt.Font("Dialog", 1, 16));
        btnGasto.setBackground(new java.awt.Color(22, 116, 93));
        btnGasto.setForeground(new java.awt.Color(255, 255, 255));
        btnGasto.setFocusPainted(false);
        btnGasto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGastoActionPerformed(evt);
            }
        });

        btnRecomendacoes.setText("Recomendações");
        btnRecomendacoes.setFont(new java.awt.Font("Dialog", 1, 16));
        btnRecomendacoes.setBackground(new java.awt.Color(22, 116, 93));
        btnRecomendacoes.setForeground(new java.awt.Color(255, 255, 255));
        btnRecomendacoes.setFocusPainted(false);
        btnRecomendacoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRecomendacoesActionPerformed(evt);
            }
        });

        lblRodape.setText("UC09 • Atividade 2");
        lblRodape.setFont(new java.awt.Font("Dialog", 0, 12));
        lblRodape.setForeground(new java.awt.Color(83, 107, 101));
        lblRodape.setHorizontalAlignment(0);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(36)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblMarca, 348, 348, 348)
                        .addComponent(lblSubtitulo, 348, 348, 348)
                        .addComponent(btnIMC, 348, 348, 348)
                        .addComponent(btnGasto, 348, 348, 348)
                        .addComponent(btnRecomendacoes, 348, 348, 348)
                        .addComponent(lblRodape, 348, 348, 348))
                    .addGap(36))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(30)
                    .addComponent(lblMarca, 42, 42, 42)
                    .addGap(3)
                    .addComponent(lblSubtitulo, 24, 24, 24)
                    .addGap(26)
                    .addComponent(btnIMC, 52, 52, 52)
                    .addGap(12)
                    .addComponent(btnGasto, 52, 52, 52)
                    .addGap(12)
                    .addComponent(btnRecomendacoes, 52, 52, 52)
                    .addGap(22)
                    .addComponent(lblRodape, 22, 22, 22)
                    .addGap(20))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnIMCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIMCActionPerformed
        abrirTela("IMC", new TelaIMC());
    }//GEN-LAST:event_btnIMCActionPerformed

    private void btnGastoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGastoActionPerformed
        abrirTela("Gasto Calórico", new TelaGastoCalorico());
    }//GEN-LAST:event_btnGastoActionPerformed

    private void btnRecomendacoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecomendacoesActionPerformed
        abrirTela("Recomendações", new TelaRecomendacoes());
    }//GEN-LAST:event_btnRecomendacoesActionPerformed

    /** A janela filha modal fica sobre a janela principal e pode ser fechada sem encerrar o programa. */
    private void abrirTela(String titulo, javax.swing.JPanel conteudo) {
        java.awt.Window proprietaria = javax.swing.SwingUtilities.getWindowAncestor(this);
        javax.swing.JDialog dialogo = new javax.swing.JDialog(
                proprietaria, titulo, java.awt.Dialog.ModalityType.APPLICATION_MODAL);
        dialogo.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        dialogo.setContentPane(conteudo);
        dialogo.pack();
        dialogo.setResizable(false);
        dialogo.setLocationRelativeTo(proprietaria);
        dialogo.setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JButton btnIMC;
    private javax.swing.JButton btnGasto;
    private javax.swing.JButton btnRecomendacoes;
    private javax.swing.JLabel lblRodape;
    // End of variables declaration//GEN-END:variables
}
