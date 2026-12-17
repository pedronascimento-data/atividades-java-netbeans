package nutrisoft;

/** Formulário Swing editável na aba Design do NetBeans. */
public class TelaGastoCalorico extends javax.swing.JPanel {

    public TelaGastoCalorico() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        grupoSexo = new javax.swing.ButtonGroup();
        lblTitulo = new javax.swing.JLabel();
        painelEntrada = new javax.swing.JPanel();
        rbMulher = new javax.swing.JRadioButton();
        rbHomem = new javax.swing.JRadioButton();
        lblPeso = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        lblAltura = new javax.swing.JLabel();
        txtAltura = new javax.swing.JTextField();
        lblIdade = new javax.swing.JLabel();
        txtIdade = new javax.swing.JTextField();
        lblAtividade = new javax.swing.JLabel();
        cmbAtividade = new javax.swing.JComboBox<String>();
        btnCalcular = new javax.swing.JButton();
        painelResultado = new javax.swing.JPanel();
        painelResultadoRotulo1 = new javax.swing.JLabel();
        lblBasal = new javax.swing.JLabel();
        painelResultadoRotulo2 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblAviso = new javax.swing.JLabel();
        lblNota = new javax.swing.JLabel();

        this.setBackground(new java.awt.Color(242, 246, 245));
        this.setOpaque(true);

        lblTitulo.setText("Cálculo de Gasto Calórico");
        lblTitulo.setFont(new java.awt.Font("Dialog", 1, 25));
        lblTitulo.setForeground(new java.awt.Color(29, 57, 52));

        painelEntrada.setBackground(new java.awt.Color(255, 255, 255));
        painelEntrada.setOpaque(true);

        rbMulher.setText("Mulher");
        rbMulher.setFont(new java.awt.Font("Dialog", 0, 15));
        rbMulher.setForeground(new java.awt.Color(56, 74, 71));
        rbMulher.setOpaque(false);
        grupoSexo.add(rbMulher);

        rbHomem.setText("Homem");
        rbHomem.setFont(new java.awt.Font("Dialog", 0, 15));
        rbHomem.setForeground(new java.awt.Color(56, 74, 71));
        rbHomem.setOpaque(false);
        grupoSexo.add(rbHomem);

        lblPeso.setText("Peso (kg):");
        lblPeso.setFont(new java.awt.Font("Dialog", 0, 15));
        lblPeso.setForeground(new java.awt.Color(56, 74, 71));

        txtPeso.setFont(new java.awt.Font("Dialog", 0, 15));
        txtPeso.setColumns(12);
        txtPeso.setToolTipText("Ex.: 70");

        lblAltura.setText("Altura (cm):");
        lblAltura.setFont(new java.awt.Font("Dialog", 0, 15));
        lblAltura.setForeground(new java.awt.Color(56, 74, 71));

        txtAltura.setFont(new java.awt.Font("Dialog", 0, 15));
        txtAltura.setColumns(12);
        txtAltura.setToolTipText("Ex.: 175");

        lblIdade.setText("Idade:");
        lblIdade.setFont(new java.awt.Font("Dialog", 0, 15));
        lblIdade.setForeground(new java.awt.Color(56, 74, 71));

        txtIdade.setFont(new java.awt.Font("Dialog", 0, 15));
        txtIdade.setColumns(12);
        txtIdade.setToolTipText("Idade em anos inteiros");

        lblAtividade.setText("Nível de atividade:");
        lblAtividade.setFont(new java.awt.Font("Dialog", 0, 15));
        lblAtividade.setForeground(new java.awt.Color(56, 74, 71));

        cmbAtividade.setFont(new java.awt.Font("Dialog", 0, 13));
        cmbAtividade.setModel(new javax.swing.DefaultComboBoxModel<String>(new String[] { "Selecione uma opção", "Sedentário", "Leve (exercício leve 1 a 3 dias/semana)", "Moderado (exercício moderado 3 a 5 dias/semana)", "Ativo (exercício pesado 5 a 6 dias/semana)", "Extremamente ativo (exercício pesado diário)" }));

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

        painelResultadoRotulo1.setText("Gasto Basal:");
        painelResultadoRotulo1.setFont(new java.awt.Font("Dialog", 0, 15));
        painelResultadoRotulo1.setForeground(new java.awt.Color(29, 57, 52));

        lblBasal.setText("—");
        lblBasal.setFont(new java.awt.Font("Dialog", 1, 17));
        lblBasal.setForeground(new java.awt.Color(12, 98, 80));

        painelResultadoRotulo2.setText("Gasto Total:");
        painelResultadoRotulo2.setFont(new java.awt.Font("Dialog", 0, 15));
        painelResultadoRotulo2.setForeground(new java.awt.Color(29, 57, 52));

        lblTotal.setText("—");
        lblTotal.setFont(new java.awt.Font("Dialog", 1, 17));
        lblTotal.setForeground(new java.awt.Color(12, 98, 80));

        lblAviso.setText(" ");
        lblAviso.setFont(new java.awt.Font("Dialog", 1, 13));
        lblAviso.setForeground(new java.awt.Color(161, 42, 55));

        lblNota.setText("Estimativas acadêmicas; não definem uma meta de ingestão.");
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
                            .addComponent(lblBasal, 332, 332, 332))
                        .addGroup(painelResultadoLayout.createSequentialGroup()
                            .addComponent(painelResultadoRotulo2, 218, 218, 218)
                            .addGap(14)
                            .addComponent(lblTotal, 332, 332, 332)))
                    .addGap(18))
        );
        painelResultadoLayout.setVerticalGroup(
            painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(painelResultadoLayout.createSequentialGroup()
                    .addGap(14)
                    .addGroup(painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(painelResultadoRotulo1, 30, 30, 30)
                        .addComponent(lblBasal, 30, 30, 30))
                    .addGap(8)
                    .addGroup(painelResultadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(painelResultadoRotulo2, 30, 30, 30)
                        .addComponent(lblTotal, 30, 30, 30))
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
                            .addComponent(rbMulher, 125, 125, 125)
                            .addGap(18)
                            .addComponent(rbHomem, 125, 125, 125))
                        .addGroup(painelEntradaLayout.createSequentialGroup()
                            .addComponent(lblPeso, 154, 154, 154)
                            .addGap(14)
                            .addComponent(txtPeso, 396, 396, 396))
                        .addGroup(painelEntradaLayout.createSequentialGroup()
                            .addComponent(lblAltura, 154, 154, 154)
                            .addGap(14)
                            .addComponent(txtAltura, 396, 396, 396))
                        .addGroup(painelEntradaLayout.createSequentialGroup()
                            .addComponent(lblIdade, 154, 154, 154)
                            .addGap(14)
                            .addComponent(txtIdade, 396, 396, 396))
                        .addGroup(painelEntradaLayout.createSequentialGroup()
                            .addComponent(lblAtividade, 154, 154, 154)
                            .addGap(14)
                            .addComponent(cmbAtividade, 396, 396, 396))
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
                        .addComponent(rbMulher, 30, 30, 30)
                        .addComponent(rbHomem, 30, 30, 30))
                    .addGap(10)
                    .addGroup(painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPeso, 36, 36, 36)
                        .addComponent(txtPeso, 36, 36, 36))
                    .addGap(10)
                    .addGroup(painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblAltura, 36, 36, 36)
                        .addComponent(txtAltura, 36, 36, 36))
                    .addGap(10)
                    .addGroup(painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblIdade, 36, 36, 36)
                        .addComponent(txtIdade, 36, 36, 36))
                    .addGap(10)
                    .addGroup(painelEntradaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblAtividade, 36, 36, 36)
                        .addComponent(cmbAtividade, 36, 36, 36))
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
                    .addComponent(painelEntrada, 296, 296, 296)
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
        lblBasal.setText("—");
        lblTotal.setText("—");
        lblAviso.setText(" ");
        try {
            Calculos.Sexo sexo = rbMulher.isSelected() ? Calculos.Sexo.MULHER
                    : rbHomem.isSelected() ? Calculos.Sexo.HOMEM : null;
            if (sexo == null) throw new IllegalArgumentException("Selecione Mulher ou Homem.");
            double peso = Calculos.lerPositivo(txtPeso.getText(), "Peso (kg)");
            double altura = Calculos.lerPositivo(txtAltura.getText(), "Altura (cm)");
            int idade = Calculos.lerIdade(txtIdade.getText());
            int indice = cmbAtividade.getSelectedIndex();
            if (indice <= 0) throw new IllegalArgumentException("Selecione o nível de atividade.");
            Calculos.Atividade atividade = Calculos.Atividade.values()[indice - 1];
            double basal = Calculos.gastoBasal(sexo, peso, altura, idade);
            double total = Calculos.gastoTotal(basal, atividade);
            lblBasal.setText(Calculos.formatar(basal) + " kcal/dia");
            lblTotal.setText(Calculos.formatar(total) + " kcal/dia");
        } catch (IllegalArgumentException ex) {
            lblAviso.setText(ex.getMessage());
        }
    }//GEN-LAST:event_btnCalcularActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup grupoSexo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel painelEntrada;
    private javax.swing.JRadioButton rbMulher;
    private javax.swing.JRadioButton rbHomem;
    private javax.swing.JLabel lblPeso;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JLabel lblAltura;
    private javax.swing.JTextField txtAltura;
    private javax.swing.JLabel lblIdade;
    private javax.swing.JTextField txtIdade;
    private javax.swing.JLabel lblAtividade;
    private javax.swing.JComboBox<String> cmbAtividade;
    private javax.swing.JButton btnCalcular;
    private javax.swing.JPanel painelResultado;
    private javax.swing.JLabel painelResultadoRotulo1;
    private javax.swing.JLabel lblBasal;
    private javax.swing.JLabel painelResultadoRotulo2;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblAviso;
    private javax.swing.JLabel lblNota;
    // End of variables declaration//GEN-END:variables
}
