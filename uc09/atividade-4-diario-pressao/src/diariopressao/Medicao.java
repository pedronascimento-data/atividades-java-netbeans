package diariopressao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

/** Registro de uma aferição, sem interpretação clínica. */
public record Medicao(LocalDate data, LocalTime hora, int sistolica,
                      int diastolica, boolean estresse) {
    public static final DateTimeFormatter DATA = DateTimeFormatter
            .ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    public static final DateTimeFormatter HORA = DateTimeFormatter
            .ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);

    public Medicao {
        if (data == null || data.getYear() < 1 || hora == null
                || sistolica <= 0 || diastolica <= 0) {
            throw new IllegalArgumentException("Informe os dados completos e valores inteiros positivos.");
        }
    }

    public String paraCsv() {
        return data.format(DATA) + ";" + hora.format(HORA) + ";" + sistolica
                + ";" + diastolica + ";" + (estresse ? "Sim" : "Não");
    }
}
