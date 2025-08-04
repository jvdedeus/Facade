package org.example;

import java.util.HashSet;
import java.util.Set;

public class ExamePsicologico {
    private Set<String> alunosReprovados = new HashSet<>();

    public void adicionarReprovado(Aluno aluno) {
        alunosReprovados.add(aluno.getNome());
    }

    public boolean estaAprovado(Aluno aluno) {
        return !alunosReprovados.contains(aluno.getNome());
    }
}
