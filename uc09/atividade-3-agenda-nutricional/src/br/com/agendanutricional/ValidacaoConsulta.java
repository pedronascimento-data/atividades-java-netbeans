package br.com.agendanutricional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/** Totalmente independente da interface, para facilitar testes das regras. */
public final class ValidacaoConsulta {
    public static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private ValidacaoConsulta() { }

    public static Consulta criar(String nome, String cpf, String telefone,
                                String idade, String data, boolean jaPaciente) {
        nome = obrigatorio(nome, "nome do paciente");
        cpf = normalizarCpf(obrigatorio(cpf, "CPF"));
        telefone = normalizarTelefone(obrigatorio(telefone, "telefone"));
        LocalDate dataConsulta = validarData(obrigatorio(data, "data da consulta"));
        Integer idadePaciente = validarIdade(idade);
        return new Consulta(nome, cpf, telefone, idadePaciente, dataConsulta, jaPaciente);
    }

    private static String obrigatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("Informe " + campo + ".");
        }
        return valor.strip();
    }

    private static String normalizarCpf(String cpf) {
        // O enunciado exige formato, não conferência de dígitos verificadores.
        if (!cpf.matches("[0-9]{11}|[0-9]{3}\\.[0-9]{3}\\.[0-9]{3}-[0-9]{2}")) {
            throw new IllegalArgumentException("CPF inválido. Use 000.000.000-00 ou 11 números.");
        }
        String n = cpf.replaceAll("[^0-9]", "");
        return n.substring(0, 3) + "." + n.substring(3, 6) + "." +
                n.substring(6, 9) + "-" + n.substring(9);
    }

    private static String normalizarTelefone(String telefone) {
        if (!telefone.matches("[0-9]{10,11}|\\([0-9]{2}\\) ?[0-9]{4,5}-[0-9]{4}")) {
            throw new IllegalArgumentException(
                    "Telefone inválido. Use (00) 00000-0000 ou (00) 0000-0000.");
        }
        String n = telefone.replaceAll("[^0-9]", "");
        int corte = n.length() - 4;
        return "(" + n.substring(0, 2) + ") " + n.substring(2, corte) + "-" + n.substring(corte);
    }

    private static LocalDate validarData(String data) {
        if (!data.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}")) {
            throw new IllegalArgumentException("Data inválida. Use o formato DD/MM/AAAA.");
        }
        try {
            LocalDate resultado = LocalDate.parse(data, FORMATO_DATA);
            if (resultado.getYear() < 1) {
                throw new IllegalArgumentException("Ano inválido.");
            }
            return resultado;
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Confira dia, mês e ano.", e);
        }
    }

    private static Integer validarIdade(String idade) {
        // Idade consta no contexto; não está entre os quatro campos obrigatórios.
        if (idade == null || idade.isBlank()) {
            return null;
        }
        try {
            if (!idade.strip().matches("[0-9]+")) {
                throw new NumberFormatException();
            }
            int valor = Integer.parseInt(idade.strip());
            if (valor < 0 || valor > 130) {
                throw new NumberFormatException();
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("A idade deve ser um número inteiro entre 0 e 130.", e);
        }
    }
}
