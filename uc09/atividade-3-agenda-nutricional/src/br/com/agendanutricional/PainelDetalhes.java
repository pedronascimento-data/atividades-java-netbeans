package br.com.agendanutricional;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

/** Tela de detalhes que recebe e mantém a referência da consulta selecionada. */
public class PainelDetalhes extends JPanel {
    private final Consulta consulta;
    final JCheckBox realizada = new JCheckBox("Consulta realizada");
    final JTextArea observacoes = new JTextArea(9, 32);
    final JButton finalizar = Estilo.botao("Finalizar", true);
    final JButton fechar = Estilo.botao("Fechar", false);

    public PainelDetalhes(Consulta consulta, RepositorioConsulta repositorio,
                          Mensagens mensagens, Runnable aoFinalizar, Runnable aoFechar) {
        super(new BorderLayout(0, 15));
        this.consulta = consulta;
        Estilo.configurarPainel(this);
        setPreferredSize(new Dimension(550, 430));

        JPanel cabecalho = new JPanel(new BorderLayout(0, 7));
        cabecalho.setOpaque(false);
        cabecalho.add(Estilo.titulo("Detalhes da consulta"), BorderLayout.NORTH);
        JLabel paciente = Estilo.subtitulo(consulta.getNome() + "   |   " +
                consulta.getData().format(ValidacaoConsulta.FORMATO_DATA));
        cabecalho.add(paciente, BorderLayout.CENTER);
        realizada.setOpaque(false);
        realizada.setSelected(consulta.isRealizada());
        realizada.setEnabled(false);
        cabecalho.add(realizada, BorderLayout.SOUTH);
        add(cabecalho, BorderLayout.NORTH);

        JPanel corpo = new JPanel(new BorderLayout(0, 7));
        corpo.setOpaque(false);
        JLabel rotulo = new JLabel("Receita e observações:");
        rotulo.setLabelFor(observacoes);
        corpo.add(rotulo, BorderLayout.NORTH);
        observacoes.setText(consulta.getObservacoes());
        observacoes.setLineWrap(true);
        observacoes.setWrapStyleWord(true);
        observacoes.setEditable(!consulta.isRealizada());
        observacoes.setBorder(new EmptyBorder(8, 8, 8, 8));
        JScrollPane rolagem = new JScrollPane(observacoes);
        rolagem.setBorder(BorderFactory.createLineBorder(Estilo.BORDA));
        corpo.add(rolagem, BorderLayout.CENTER);
        add(corpo, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        acoes.setOpaque(false);
        acoes.add(fechar);
        acoes.add(finalizar);
        finalizar.setVisible(!consulta.isRealizada());
        add(acoes, BorderLayout.SOUTH);

        fechar.addActionListener(e -> aoFechar.run());
        finalizar.addActionListener(e -> {
            try {
                repositorio.finalizar(this.consulta, observacoes.getText());
                realizada.setSelected(true);
                observacoes.setEditable(false);
                finalizar.setVisible(false);
                aoFinalizar.run();
            } catch (IllegalArgumentException | IllegalStateException ex) {
                mensagens.erro(this, ex.getMessage());
            }
        });
    }
}
