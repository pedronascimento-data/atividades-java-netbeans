package br.com.agendanutricional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Lista em memória, compartilhada pelas três telas. */
public class RepositorioConsulta {
    private final List<Consulta> consultas = new ArrayList<>();

    public void adicionar(Consulta consulta) {
        consultas.add(Objects.requireNonNull(consulta));
    }

    public void excluir(Consulta consulta) {
        if (!consultas.remove(consulta)) {
            throw new IllegalArgumentException("A consulta selecionada não existe mais.");
        }
    }

    public List<Consulta> listar() {
        return List.copyOf(consultas);
    }

    public void finalizar(Consulta consulta, String observacoes) {
        if (!consultas.contains(consulta)) {
            throw new IllegalArgumentException("A consulta selecionada não existe mais.");
        }
        consulta.finalizar(observacoes);
    }
}
