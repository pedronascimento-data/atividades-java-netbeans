package br.com.agendanutricional;

import java.util.List;
import java.time.LocalDate;
import javax.swing.table.AbstractTableModel;

/** Modelo de tabela somente para leitura. A lista permanece no repositório. */
public class ModeloTabelaConsulta extends AbstractTableModel {
    private static final String[] COLUNAS = {
        "Paciente", "CPF", "Telefone", "Idade", "Data da consulta", "Já era paciente?", "Realizada?"
    };
    private List<Consulta> consultas = List.of();

    public void atualizar(List<Consulta> lista) {
        consultas = List.copyOf(lista);
        fireTableDataChanged();
    }

    public Consulta getConsulta(int linha) { return consultas.get(linha); }
    @Override public int getRowCount() { return consultas.size(); }
    @Override public int getColumnCount() { return COLUNAS.length; }
    @Override public String getColumnName(int coluna) { return COLUNAS[coluna]; }
    @Override public boolean isCellEditable(int linha, int coluna) { return false; }
    @Override public Class<?> getColumnClass(int coluna) {
        return switch (coluna) {
            case 3 -> Integer.class;
            case 4 -> LocalDate.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        Consulta c = consultas.get(linha);
        return switch (coluna) {
            case 0 -> c.getNome();
            case 1 -> c.getCpf();
            case 2 -> c.getTelefone();
            case 3 -> c.getIdade();
            case 4 -> c.getData();
            case 5 -> c.isPacienteExistente() ? "Sim" : "Não";
            case 6 -> c.isRealizada() ? "Sim" : "Não";
            default -> throw new IndexOutOfBoundsException("Coluna inválida.");
        };
    }
}
