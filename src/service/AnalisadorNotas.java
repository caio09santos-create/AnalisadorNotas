package service;

import model.Aluno;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class AnalisadorNotas {

    private final List<Aluno> alunos;
    private final double notaMinima;

    public AnalisadorNotas(List<Aluno> alunos, double notaMinima) {
        this.alunos = alunos;
        this.notaMinima = notaMinima;
    }

    public double media() {
        return alunos.stream()
                .mapToDouble(Aluno::nota)
                .average()
                .orElse(0);
    }

    public double desvioPadrao() {
        double media = media();
        double variancia = alunos.stream()
                .mapToDouble(a -> Math.pow(a.nota() - media, 2))
                .average()
                .orElse(0);
        return Math.sqrt(variancia);
    }

    public Optional<Aluno> maiorNota() {
        return alunos.stream().max(Comparator.comparingDouble(Aluno::nota));
    }

    public Optional<Aluno> menorNota() {
        return alunos.stream().min(Comparator.comparingDouble(Aluno::nota));
    }

    public List<Aluno> aprovados() {
        return alunos.stream().filter(a -> a.nota() >= notaMinima).toList();
    }

    public List<Aluno> reprovados() {
        return alunos.stream().filter(a -> a.nota() < notaMinima).toList();
    }
}