package nutrisoft;

/** Formulário Swing editável na aba Design do NetBeans. */
public class TelaRecomendacoes extends javax.swing.JPanel {

    public TelaRecomendacoes() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblTitulo = new javax.swing.JLabel();
        painelEntrada = new javax.swing.JPanel();
        lblCalorias = new javax.swing.JLabel();
        txtCalorias = new javax.swing.JTextField();
        btnCalcular = new javax.swing.JButton();
        painelResultado = new javax.swing.JPanel();
        painelResultadoRotulo1 = new javax.swing.JLabel();
        lblCarboidratos = new javax.swing.JLabel();
        painelResultadoRotulo2 = new javax.swing.JLabel();
        lblProteinas = new javax.swing.JLabel();
        painelResultadoRotulo3 = new javax.swing.JLabel();
        lblGorduras = new javax.swing.JLabel();
        lblAviso = new javax.swing.JLabel();
        lblNota = new javax.swing.JLabel();

        this.setBackground(new java.awt.Color(242, 246, 245));
        this.setOpaque(true);

        lblTitulo.setText("Recomendações");
        lblTitulo.setFont(new java.awt.Font("Dialog", 1, 25));
        lblTitulo.setForeground(new java.awt.Color(29, 57, 52));

        painelEntrada.setBackground(new java.awt.Color(255, 255, 255));
        painelEntrada.setOpaque(true);

        lblCalorias.setText("Calorias diárias (kcal):");
        lblCalorias.setFont(new java.awt.Font("Dialog", 0, 15));
        lblCalorias.setForeground(new java.awt.Color(56, 74, 71));

        txtCalorias.setFont(new java.awt.Font("Dialog", 0, 15));
        txtCalorias.setColumns(12);
        txtCalorias.setToolTipText("Ex.: 2000 (valor inserido pelo utilizador)");

        btnCalcular.setText("Calcular");
        btnCalcular.setFont(new java.awt.Font("Dialog", 1, 14));
        btnCalcular.setBackground(new java.awt.Color(22, 116, 93));
        btnCalcular.setForeground(new java.awt.Color(255, 255, 255));
        btnCalcular.setFocusPainted(false);
        btnCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularActionPerformed(evt);
            }
        });

        painelResultado.setBackground(new java.awt.Color(228, 241, 236));
        painelResultado.setOpaque(true);

        painelResultadoRotulo1.setText("Carboidratos (50%):");
        painelResultadoRotulo1.setFont(new java.awt.Font("Dialog", 0, 15));
        painelResultadoRotulo1.setForeground(new java.awt.Color(29, 57, 52));

        lblCarboidratos.setText("—");
        lblCarboidratos.setFont(new java.awt.Font("Dialog", 1, 17));
        lblCarboidratos.setForeground(new java.awt.Color(12, 98, 80));

        painelResultadoRotulo2.setText("Proteína (25%):");
        painelResultadoRotulo2.setFont(new java.awt.Font("Dialog", 0, 15));
        painelResultadoRotulo2.setForeground(new java.awt.Color(29, 57, 52));

        lblProteinas.setText("—");
        lblProteinas.setFont(new java.awt.Font("Dialog", 1, 17));
        lblProteinas.setForeground(new java.awt.Color(12, 98, 80));

        painelResultadoRotulo3.setText("Gordura (25%):");
        painelResultadoRotulo3.setFont(new java.awt.Font("Dialog", 0, 15));
        painelResultadoRotulo3.setForeground(new java.awt.Color(29, 57, 52));

        lblGorduras.setText("—");
        lblGorduras.setFont(new java.awt.Font("Dialog", 1, 17));
        lblGorduras.setForeground(new java.awt.Color(12, 98, 80));

        lblAviso.setText(" ");
        lblAviso.setFont(new java.awt.Font("Dialog", 1, 13));
        lblAviso.setForeground(new java.awt.Color(161, 42, 55));

        lblNota.setText("Distribuição matemática para fins acadêmicos; não é prescrição.");
        lblNota.setFont(new java.awt.Font("Dialog", 0, 12));
        lblNota.setForeground(new java.awt.Color(83, 107, 101));

        javax.swing.GroupLayout painelResultadoLayout = new javax.swing.GroupLayout(painelResultado);
        painelResultado.setLayout(painelResultadoLayout);
        painelResultadoLayout.setHorizontalGroup(
            painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelResultadoLayout.createSequentialGroup()
                    .addGap(18)
                    .addGroup(painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(painelResultadoLayout.createSequentialGroup()
                            .addComponent(painelResultadoRotulo1, 218, 218, 218)
                            .addGap(14)
                            .addComponent(lblCarboidratos, 332, 332, 332))
                        .addGroup(painelResultadoLayout.createSequentialGroup()
                            .addComponent(painelResultadoRotulo2, 218, 218, 218)
                            .addGap(14)
                            .addComponent(lblProteinas, 332, 332, 332))
                        .addGroup(painelResultadoLayout.createSequentialGroup()
                            .addComponent(painelResultadoRotulo3, 218, 218, 218)
                            .addGap(14)
                            .addComponent(lblGorduras, 332, 332, 332)))
                    .addGap(18))
        );
        painelResultadoLayout.setVerticalGroup(
            painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelResultadoLayout.createSequentialGroup()
                    .addGap(14)
                    .addGroup(painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(painelResultadoRotulo1, 30, 30, 30)
                        .addComponent(lblCarboidratos, 30, 30, 30))
                    .addGap(8)
                    .addGroup(painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(painelResultadoRotulo2, 30, 30, 30)
                        .addComponent(lblProteinas, 30, 30, 30))
                    .addGap(8)
                    .addGroup(painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(painelResultadoRotulo3, 30, 30, 30)
                        .addComponent(lblGorduras, 30, 30, 30))
                    .addGap(14))
        );

        javax.swing.GroupLayout painelEntradaLayout = new javax.swing.GroupLayout(painelEntrada);
        painelEntrada.setLayout(painelEntradaLayout);
        painelEntradaLayout.setHorizontalGroup(
            painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelEntradaLayout.createSequentialGroup()
                    .addGap(18)
                    .addGroup(painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(painelEntradaLayout.createSequentialGroup()
                            .addComponent(lblCalorias, 178, 178, 178)
                            .addGap(14)
                            .addComponent(txtCalorias, 372, 372, 372))
                        .addGroup(painelEntradaLayout.createSequentialGroup()
                            .addGap(404)
                            .addComponent(btnCalcular, 160, 160, 160)))
                    .addGap(18))
        );
        painelEntradaLayout.setVerticalGroup(
            painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelEntradaLayout.createSequentialGroup()
                    .addGap(16)
                    .addGroup(painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCalorias, 36, 36, 36)
                        .addComponent(txtCalorias, 36, 36, 36))
                    .addGap(10)
                    .addComponent(btnCalcular, 40, 40, 40)
                    .addGap(16))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(24)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblTitulo, 600, 600, 600)
                        .addComponent(painelEntrada, 600, 600, 600)
                        .addComponent(painelResultado, 600, 600, 600)
                        .addComponent(lblAviso, 600, 600, 600)
                        .addComponent(lblNota, 600, 600, 600))
                    .addGap(24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(22)
                    .addComponent(lblTitulo, 34, 34, 34)
                    .addGap(14)
                    .addComponent(painelEntrada, 118, 118, 118)
                    .addGap(12)
                    .addComponent(painelResultado, 134, 134, 134)
                    .addGap(10)
                    .addComponent(lblAviso, 22, 22, 22)
                    .addGap(4)
                    .addComponent(lblNota, 22, 22, 22)
                    .addGap(16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
        lblCarboidratos.setText("—");
        lblProteinas.setText("—");
        lblGorduras.setText("—");
        lblAviso.setText(" ");
        try {
            double calorias = Calculos.lerPositivo(txtCalorias.getText(), "Calorias diárias");
            double carboidratos = Calculos.carboidratos(calorias);
            double proteinas = Calculos.proteinas(calorias);
            double gorduras = Calculos.gorduras(calorias);
            lblCarboidratos.setText(Calculos.formatar(carboidratos) + " g");
            lblProteinas.setText(Calculos.formatar(proteinas) + " g");
            lblGorduras.setText(Calculos.formatar(gorduras) + " g");
        } catch (IllegalArgumentException ex) {
            lblAviso.setText(ex.getMessage());
        }
    }//GEN-LAST:event_btnCalcularActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel painelEntrada;
    private javax.swing.JLabel lblCalorias;
    private javax.swing.JTextField txtCalorias;
    private javax.swing.JButton btnCalcular;
    private javax.swing.JPanel painelResultado;
    private javax.swing.JLabel painelResultadoRotulo1;
    private javax.swing.JLabel lblCarboidratos;
    private javax.swing.JLabel painelResultadoRotulo2;
    private javax.swing.JLabel lblProteinas;
    private javax.swing.JLabel painelResultadoRotulo3;
    private javax.swing.JLabel lblGorduras;
    private javax.swing.JLabel lblAviso;
    private javax.swing.JLabel lblNota;
    // End of variables declaration//GEN-END:variables
}
