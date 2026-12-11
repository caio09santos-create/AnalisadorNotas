import model.Aluno;
import service.AnalisadorNotas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final double NOTA_MINIMA = 7.0;

    public static void main(String[] args) {
        List<Aluno> alunos = new ArrayList<>();
        System.out.println("=== Analisador de Notas ===");

        while (true) {
            System.out.print("\nNome do aluno (ou ENTER para finalizar): ");
            String nome = sc.nextLine().trim();
            if (nome.isEmpty()) break;

            double nota = lerNota();
            alunos.add(new Aluno(nome, nota));
        }

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        exibirRelatorio(new AnalisadorNotas(alunos, NOTA_MINIMA));
    }

    private static double lerNota() {
        while (true) {
            System.out.print("Nota (0 a 10): ");
            String entrada = sc.nextLine().trim().replace(",", ".");
            try {
                double nota = Double.parseDouble(entrada);
                if (nota >= 0 && nota <= 10) return nota;
                System.out.println("A nota deve estar entre 0 e 10.");
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Exemplo: 7.5");
            }
        }
    }

    private static void exibirRelatorio(AnalisadorNotas an) {
        System.out.println("\n=== Relatório ===");
        System.out.printf("Média da turma: %.2f%n", an.media());
        System.out.printf("Desvio padrão: %.2f%n", an.desvioPadrao());

        an.maiorNota().ifPresent(a ->
                System.out.printf("Maior nota: %s (%.1f)%n", a.nome(), a.nota()));
        an.menorNota().ifPresent(a ->
                System.out.printf("Menor nota: %s (%.1f)%n", a.nome(), a.nota()));

        System.out.println("\nAprovados (" + an.aprovados().size() + "):");
        an.aprovados().forEach(a ->
                System.out.printf("  - %s: %.1f%n", a.nome(), a.nota()));

        System.out.println("\nReprovados (" + an.reprovados().size() + "):");
        an.reprovados().forEach(a ->
                System.out.printf("  - %s: %.1f%n", a.nome(), a.nota()));
    }
}