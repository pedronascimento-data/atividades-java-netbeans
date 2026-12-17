package diariopressao;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/** Leitura e gravação do histórico CSV local, sem banco de dados nem rede. */
public final class ArquivoMedicoes {
    public static final String CABECALHO = "Data;Hora;Sistólica (mmHg);Diastólica (mmHg);Estresse";
    private final Path arquivo;

    public ArquivoMedicoes(Path arquivo) {
        this.arquivo = arquivo.toAbsolutePath().normalize();
    }

    public static ArquivoMedicoes padrao() {
        return new ArquivoMedicoes(Path.of(System.getProperty("user.home"), "DiarioPressao", "medicoes.csv"));
    }

    public Path getArquivo() { return arquivo; }

    public List<Medicao> carregar() throws IOException {
        // notExists permite distinguir um arquivo inexistente de uma falha de acesso.
        if (Files.notExists(arquivo)) return List.of();
        List<String> linhas = Files.readAllLines(arquivo, StandardCharsets.UTF_8);
        if (linhas.isEmpty()) return List.of();
        String cabecalho = linhas.get(0).replaceFirst("^\uFEFF", "");
        if (!cabecalho.equals(CABECALHO)) {
            throw new IOException("O cabeçalho do histórico CSV não é reconhecido.");
        }
        List<Medicao> medicoes = new ArrayList<>();
        for (int i = 1; i < linhas.size(); i++) {
            if (linhas.get(i).isBlank()) continue;
            try {
                medicoes.add(Validacao.lerCsv(linhas.get(i)));
            } catch (IllegalArgumentException ex) {
                throw new IOException("O histórico contém dados inválidos na linha " + (i + 1) + ".", ex);
            }
        }
        return List.copyOf(medicoes);
    }

    /**
     * Recarrega o histórico, acrescenta uma medição e substitui o arquivo
     * somente após escrever todos os dados. Em falha, não trunca o histórico.
     */
    public List<Medicao> salvar(Medicao medicao) throws IOException {
        List<Medicao> medicoes = new ArrayList<>(carregar());
        medicoes.add(medicao);
        Path pasta = arquivo.getParent();
        Files.createDirectories(pasta);
        Path temporario = Files.createTempFile(pasta, "medicoes-", ".tmp");
        try {
            List<String> linhas = new ArrayList<>();
            linhas.add(CABECALHO);
            for (Medicao registro : medicoes) linhas.add(registro.paraCsv());
            Files.write(temporario, linhas, StandardCharsets.UTF_8);
            try {
                Files.move(temporario, arquivo, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporario);
        }
        return List.copyOf(medicoes);
    }
}
