package nutrisoft;

/** Formulário Swing editável na aba Design do NetBeans. */
public class TelaIMC extends javax.swing.JPanel {

    public TelaIMC() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblTitulo = new javax.swing.JLabel();
        painelEntrada = new javax.swing.JPanel();
        lblAltura = new javax.swing.JLabel();
        txtAltura = new javax.swing.JTextField();
        lblPeso = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        btnCalcular = new javax.swing.JButton();
        painelResultado = new javax.swing.JPanel();
        painelResultadoRotulo1 = new javax.swing.JLabel();
        lblResultado = new javax.swing.JLabel();
        painelResultadoRotulo2 = new javax.swing.JLabel();
        lblInterpretacao = new javax.swing.JLabel();
        lblAviso = new javax.swing.JLabel();
        lblNota = new javax.swing.JLabel();

        this.setBackground(new java.awt.Color(242, 246, 245));
        this.setOpaque(true);

        lblTitulo.setText("Cálculo de IMC");
        lblTitulo.setFont(new java.awt.Font("Dialog", 1, 25));
        lblTitulo.setForeground(new java.awt.Color(29, 57, 52));

        painelEntrada.setBackground(new java.awt.Color(255, 255, 255));
        painelEntrada.setOpaque(true);

        lblAltura.setText("Altura (m):");
        lblAltura.setFont(new java.awt.Font("Dialog", 0, 15));
        lblAltura.setForeground(new java.awt.Color(56, 74, 71));

        txtAltura.setFont(new java.awt.Font("Dialog", 0, 15));
        txtAltura.setColumns(12);
        txtAltura.setToolTipText("Ex.: 1,75");

        lblPeso.setText("Peso (kg):");
        lblPeso.setFont(new java.awt.Font("Dialog", 0, 15));
        lblPeso.setForeground(new java.awt.Color(56, 74, 71));

        txtPeso.setFont(new java.awt.Font("Dialog", 0, 15));
        txtPeso.setColumns(12);
        txtPeso.setToolTipText("Ex.: 70,5");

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

        painelResultadoRotulo1.setText("Resultado:");
        painelResultadoRotulo1.setFont(new java.awt.Font("Dialog", 0, 15));
        painelResultadoRotulo1.setForeground(new java.awt.Color(29, 57, 52));

        lblResultado.setText("—");
        lblResultado.setFont(new java.awt.Font("Dialog", 1, 17));
        lblResultado.setForeground(new java.awt.Color(12, 98, 80));

        painelResultadoRotulo2.setText("Interpretação:");
        painelResultadoRotulo2.setFont(new java.awt.Font("Dialog", 0, 15));
        painelResultadoRotulo2.setForeground(new java.awt.Color(29, 57, 52));

        lblInterpretacao.setText("—");
        lblInterpretacao.setFont(new java.awt.Font("Dialog", 1, 17));
        lblInterpretacao.setForeground(new java.awt.Color(12, 98, 80));

        lblAviso.setText(" ");
        lblAviso.setFont(new java.awt.Font("Dialog", 1, 13));
        lblAviso.setForeground(new java.awt.Color(161, 42, 55));

        lblNota.setText("Estimativa acadêmica para adultos; não é diagnóstico.");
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
                            .addComponent(lblResultado, 332, 332, 332))
                        .addGroup(painelResultadoLayout.createSequentialGroup()
                            .addComponent(painelResultadoRotulo2, 218, 218, 218)
                            .addGap(14)
                            .addComponent(lblInterpretacao, 332, 332, 332)))
                    .addGap(18))
        );
        painelResultadoLayout.setVerticalGroup(
            painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelResultadoLayout.createSequentialGroup()
                    .addGap(14)
                    .addGroup(painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(painelResultadoRotulo1, 30, 30, 30)
                        .addComponent(lblResultado, 30, 30, 30))
                    .addGap(8)
                    .addGroup(painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(painelResultadoRotulo2, 30, 30, 30)
                        .addComponent(lblInterpretacao, 30, 30, 30))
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
                            .addComponent(lblAltura, 154, 154, 154)
                            .addGap(14)
                            .addComponent(txtAltura, 396, 396, 396))
                        .addGroup(painelEntradaLayout.createSequentialGroup()
                            .addComponent(lblPeso, 154, 154, 154)
                            .addGap(14)
                            .addComponent(txtPeso, 396, 396, 396))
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
                        .addComponent(lblAltura, 36, 36, 36)
                        .addComponent(txtAltura, 36, 36, 36))
                    .addGap(10)
                    .addGroup(painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPeso, 36, 36, 36)
                        .addComponent(txtPeso, 36, 36, 36))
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
                    .addComponent(painelEntrada, 164, 164, 164)
                    .addGap(12)
                    .addComponent(painelResultado, 96, 96, 96)
                    .addGap(10)
                    .addComponent(lblAviso, 22, 22, 22)
                    .addGap(4)
                    .addComponent(lblNota, 22, 22, 22)
                    .addGap(16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
        lblResultado.setText("—");
        lblInterpretacao.setText("—");
        lblAviso.setText(" ");
        try {
            double altura = Calculos.lerPositivo(txtAltura.getText(), "Altura (m)");
            double peso = Calculos.lerPositivo(txtPeso.getText(), "Peso (kg)");
            double imc = Calculos.imc(peso, altura);
            lblResultado.setText(Calculos.formatar(imc) + " kg/m²");
            lblInterpretacao.setText(Calculos.classificarIMC(imc));
        } catch (IllegalArgumentException ex) {
            lblAviso.setText(ex.getMessage());
        }
    }//GEN-LAST:event_btnCalcularActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel painelEntrada;
    private javax.swing.JLabel lblAltura;
    private javax.swing.JTextField txtAltura;
    private javax.swing.JLabel lblPeso;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JButton btnCalcular;
    private javax.swing.JPanel painelResultado;
    private javax.swing.JLabel painelResultadoRotulo1;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JLabel painelResultadoRotulo2;
    private javax.swing.JLabel lblInterpretacao;
    private javax.swing.JLabel lblAviso;
    private javax.swing.JLabel lblNota;
    // End of variables declaration//GEN-END:variables
}
