package br.com.agendanutricional;

import java.time.LocalDate;
import java.util.Objects;

/** Representa uma consulta cadastrada e seu estado de realização. */
public class Consulta {
    private final String nome;
    private final String cpf;
    private final String telefone;
    private final Integer idade;
    private final LocalDate data;
    private final boolean pacienteExistente;
    private boolean realizada;
    private String observacoes = "";

    public Consulta(String nome, String cpf, String telefone, Integer idade,
                    LocalDate data, boolean pacienteExistente) {
        this.nome = Objects.requireNonNull(nome);
        this.cpf = Objects.requireNonNull(cpf);
        this.telefone = Objects.requireNonNull(telefone);
        this.idade = idade;
        this.data = Objects.requireNonNull(data);
        this.pacienteExistente = pacienteExistente;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
    public Integer getIdade() { return idade; }
    public LocalDate getData() { return data; }
    public boolean isPacienteExistente() { return pacienteExistente; }
    public boolean isRealizada() { return realizada; }
    public String getObservacoes() { return observacoes; }

    /** Finaliza uma única vez, com observações obrigatórias. */
    public void finalizar(String texto) {
        if (realizada) {
            throw new IllegalStateException("Esta consulta já foi realizada.");
        }
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Informe a receita ou as observações da consulta.");
        }
        observacoes = texto.strip();
        realizada = true;
    }
}
