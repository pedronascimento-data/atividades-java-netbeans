package br.com.agendanutricional;

import java.awt.Dimension;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/** Ponto de entrada da aplicação desktop. */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::iniciar);
    }

    private static void iniciar() {
        try {
            // Aparência padrão do sistema; nenhuma dependência externa.
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException |
                 IllegalAccessException | UnsupportedLookAndFeelException e) {
            // Swing mantém seu tema padrão se o tema nativo estiver indisponível.
        }
        RepositorioConsulta repositorio = new RepositorioConsulta();
        Mensagens mensagens = Mensagens.swing();
        JFrame janela = new JFrame("Agenda nutricional");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        PainelPrincipal painel = new PainelPrincipal(repositorio, mensagens,
                atualizar -> abrirCadastro(janela, repositorio, mensagens, atualizar),
                (consulta, atualizar) -> abrirDetalhes(janela, consulta, repositorio, mensagens, atualizar));
        janela.setContentPane(painel);
        janela.pack();
        janela.setMinimumSize(new Dimension(850, 430));
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }

    private static void abrirCadastro(JFrame pai, RepositorioConsulta repositorio,
                                       Mensagens mensagens, Runnable atualizar) {
        JDialog janela = dialogo(pai, "Nova consulta");
        PainelCadastro painel = new PainelCadastro(repositorio, mensagens,
                () -> { atualizar.run(); janela.dispose(); }, janela::dispose);
        janela.setContentPane(painel);
        janela.getRootPane().setDefaultButton(painel.cadastrar);
        exibir(janela);
    }

    private static void abrirDetalhes(JFrame pai, Consulta consulta, RepositorioConsulta repositorio,
                                       Mensagens mensagens, Runnable atualizar) {
        JDialog janela = dialogo(pai, "Detalhes da consulta");
        PainelDetalhes painel = new PainelDetalhes(consulta, repositorio, mensagens,
                () -> { atualizar.run(); janela.dispose(); }, janela::dispose);
        janela.setContentPane(painel);
        exibir(janela);
    }

    private static JDialog dialogo(JFrame pai, String titulo) {
        JDialog janela = new JDialog(pai, titulo, true);
        janela.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        janela.setResizable(false);
        return janela;
    }

    private static void exibir(JDialog janela) {
        janela.pack();
        janela.setLocationRelativeTo(janela.getOwner());
        janela.setVisible(true);
    }
}
