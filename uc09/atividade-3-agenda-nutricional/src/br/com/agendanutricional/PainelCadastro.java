package br.com.agendanutricional;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/** Tela de cadastro: coleta campos, valida e salva na lista compartilhada. */
public class PainelCadastro extends JPanel {
    final JTextField nome = Estilo.campo("nome", "Nome completo do paciente");
    final JTextField telefone = Estilo.campo("telefone", "(00) 00000-0000");
    final JTextField cpf = Estilo.campo("cpf", "000.000.000-00");
    final JTextField idade = Estilo.campo("idade", "Idade em anos (opcional)");
    final JTextField data = Estilo.campo("data", "DD/MM/AAAA");
    final JCheckBox paciente = new JCheckBox("Já é paciente");
    final JButton cadastrar = Estilo.botao("Cadastrar", true);
    final JButton cancelar = Estilo.botao("Cancelar", false);

    public PainelCadastro(RepositorioConsulta repositorio, Mensagens mensagens,
                          Runnable aoCadastrar, Runnable aoCancelar) {
        super(new BorderLayout(0, 16));
        Estilo.configurarPainel(this);
        setPreferredSize(new Dimension(550, 480));

        JPanel cabecalho = new JPanel(new BorderLayout(0, 5));
        cabecalho.setOpaque(false);
        cabecalho.add(Estilo.titulo("Cadastrar consulta"), BorderLayout.NORTH);
        cabecalho.add(Estilo.subtitulo("Preencha os dados do paciente."), BorderLayout.SOUTH);
        add(cabecalho, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setOpaque(false);
        linha(formulario, 0, "Nome do paciente *", nome);
        linha(formulario, 1, "CPF *", cpf);
        linha(formulario, 2, "Telefone *", telefone);
        linha(formulario, 3, "Idade (anos)", idade);
        linha(formulario, 4, "Data (DD/MM/AAAA) *", data);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 1;
        c.gridy = 5;
        c.anchor = GridBagConstraints.LINE_START;
        c.insets = new Insets(10, 0, 2, 0);
        paciente.setOpaque(false);
        formulario.add(paciente, c);
        add(formulario, BorderLayout.CENTER);

        JPanel rodape = new JPanel(new BorderLayout(0, 8));
        rodape.setOpaque(false);
        rodape.add(Estilo.subtitulo("* Campos obrigatórios"), BorderLayout.NORTH);
        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        acoes.setOpaque(false);
        acoes.add(cancelar);
        acoes.add(cadastrar);
        rodape.add(acoes, BorderLayout.SOUTH);
        add(rodape, BorderLayout.SOUTH);

        cancelar.addActionListener(e -> aoCancelar.run());
        cadastrar.addActionListener(e -> {
            try {
                Consulta consulta = ValidacaoConsulta.criar(nome.getText(), cpf.getText(),
                        telefone.getText(), idade.getText(), data.getText(), paciente.isSelected());
                repositorio.adicionar(consulta);
                aoCadastrar.run();
            } catch (IllegalArgumentException ex) {
                mensagens.erro(this, ex.getMessage());
            }
        });
    }

    private void linha(JPanel p, int n, String texto, JTextField campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = n;
        c.anchor = GridBagConstraints.LINE_START;
        c.insets = new Insets(5, 0, 5, 16);
        JLabel label = new JLabel(texto);
        label.setLabelFor(campo);
        label.setForeground(Estilo.TEXTO);
        p.add(label, c);
        c.gridx = 1;
        c.insets = new Insets(5, 0, 5, 0);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        p.add(campo, c);
    }
}
