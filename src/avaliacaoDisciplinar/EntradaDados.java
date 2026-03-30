package avaliacaoDisciplinar;

import java.util.Scanner;

public class EntradaDados {

    private static final double FREQUENCIA_MINIMA = 75.0;

    public static Aluno lerAluno(Scanner sc) {
        System.out.print("Nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("Frequência (%): ");
        double frequencia = Double.parseDouble(sc.nextLine());

        Semestre semestre = reprovadoPorFrequencia(frequencia) ? semestreVazio() : lerSemestre(sc);

        return new AlunoSimples(nome, semestre, frequencia);
    }

    public static boolean reprovadoPorFrequencia(double frequencia) {
        return frequencia < FREQUENCIA_MINIMA;
    }

    public static double lerNota(Scanner sc, String rotulo) {
        System.out.print(rotulo);
        return Double.parseDouble(sc.nextLine());
    }

    private static Semestre lerSemestre(Scanner sc) {
        Bimestre b1 = lerBimestre(sc, "1º Bimestre");
        Bimestre b2 = lerBimestre(sc, "2º Bimestre");
        return new SemestreSimples(b1, b2);
    }

    private static Bimestre lerBimestre(Scanner sc, String titulo) {
        System.out.println(titulo + ":");
        Bimestre bimestre = new BimestreSimples();
        System.out.print("  Número de avaliações: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <= n; i++) {
            System.out.print("  Avaliação " + i + " - Descrição: ");
            String desc = sc.nextLine();
            System.out.print("  Avaliação " + i + " - Nota: ");
            double nota = Double.parseDouble(sc.nextLine());
            bimestre.adicionar(new AvaliacaoSimples(desc, nota));
        }
        return bimestre;
    }

    private static Semestre semestreVazio() {
        return new SemestreSimples(new BimestreSimples(), new BimestreSimples());
    }
}