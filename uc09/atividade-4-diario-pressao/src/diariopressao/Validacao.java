package diariopressao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/** Conversão segura dos dados digitados. */
public final class Validacao {
    private Validacao() { }

    public static Medicao criar(String data, String hora, String sistolica,
                               String diastolica, boolean estresse) {
        return new Medicao(lerData(data), lerHora(hora),
                lerPressao(sistolica, "pressão sistólica"),
                lerPressao(diastolica, "pressão diastólica"), estresse);
    }

    private static String obrigatorio(String entrada, String campo) {
        if (entrada == null || entrada.isBlank()) {
            throw new IllegalArgumentException("Preencha o campo " + campo + ".");
        }
        return entrada.strip();
    }

    public static LocalDate lerData(String entrada) {
        String data = obrigatorio(entrada, "Data");
        try {
            if (!data.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}")) throw new DateTimeParseException("", data, 0);
            LocalDate valor = LocalDate.parse(data, Medicao.DATA);
            if (valor.getYear() < 1) throw new DateTimeParseException("", data, 0);
            return valor;
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Data inválida. Use DD/MM/AAAA e confira o calendário.");
        }
    }

    public static LocalTime lerHora(String entrada) {
        String hora = obrigatorio(entrada, "Hora");
        try {
            if (!hora.matches("[0-9]{2}:[0-9]{2}")) throw new DateTimeParseException("", hora, 0);
            return LocalTime.parse(hora, Medicao.HORA);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Hora inválida. Use HH:MM (formato de 24 horas).");
        }
    }

    public static int lerPressao(String entrada, String campo) {
        String valor = obrigatorio(entrada, campo);
        try {
            if (!valor.matches("[0-9]+")) throw new NumberFormatException();
            int n = Integer.parseInt(valor);
            if (n <= 0) throw new NumberFormatException();
            return n;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Informe " + campo + " com um número inteiro maior que zero.");
        }
    }

    static Medicao lerCsv(String linha) {
        String[] dados = linha.split(";", -1);
        if (dados.length != 5 || !(dados[4].equals("Sim") || dados[4].equals("Não"))) {
            throw new IllegalArgumentException("Linha CSV inválida.");
        }
        return criar(dados[0], dados[1], dados[2], dados[3], dados[4].equals("Sim"));
    }
}
