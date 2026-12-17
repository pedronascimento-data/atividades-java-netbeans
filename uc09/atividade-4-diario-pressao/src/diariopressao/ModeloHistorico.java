package diariopressao;

import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Tabela somente para leitura, com atualização após cada gravação. */
public final class ModeloHistorico extends AbstractTableModel {
    private static final String[] COLUNAS = {"Data", "Hora", "Sistólica (mmHg)", "Diastólica (mmHg)", "Estresse"};
    private List<Medicao> medicoes = List.of();

    public void atualizar(List<Medicao> registros) {
        medicoes = List.copyOf(registros);
        fireTableDataChanged();
    }

    @Override public int getRowCount() { return medicoes.size(); }
    @Override public int getColumnCount() { return COLUNAS.length; }
    @Override public String getColumnName(int coluna) { return COLUNAS[coluna]; }
    @Override public boolean isCellEditable(int linha, int coluna) { return false; }
    @Override public Object getValueAt(int linha, int coluna) {
        Medicao m = medicoes.get(linha);
        return switch (coluna) {
            case 0 -> m.data().format(Medicao.DATA);
            case 1 -> m.hora().format(Medicao.HORA);
            case 2 -> m.sistolica();
            case 3 -> m.diastolica();
            case 4 -> m.estresse() ? "Sim" : "Não";
            default -> throw new IndexOutOfBoundsException();
        };
    }
}
