package avaliacaoDisciplinar;

import java.util.Scanner;

public class Exibicao {

    public static void exibirAluno(Aluno aluno, RegraAvaliacao regra) {
        System.out.println("=== " + aluno.nome() + " ===");
        exibirBimestre("1º Bimestre", aluno.semestre().primeiroBimestre());
        exibirBimestre("2º Bimestre", aluno.semestre().segundoBimestre());
        System.out.printf("Média semestre:   %.2f%n", aluno.semestre().media());
        System.out.printf("Frequência:       %.1f%%%n", aluno.frequencia());
        System.out.println("Situação parcial: " + regra.situacaoParcial(aluno));
    }

    public static void exibirRecuperacaoSeApto(Aluno aluno, RegraAvaliacao regra, Scanner sc) {
        if (!regra.podeRecuperar(aluno)) return;
        double recuperacao = EntradaDados.lerNota(sc, "Nota de recuperação: ");
        System.out.printf("Média final:      %.2f%n", regra.mediaFinal(aluno, recuperacao));
        System.out.println("Situação final:   " + regra.situacaoFinal(aluno, recuperacao));
    }

    private static void exibirBimestre(String titulo, Bimestre bimestre) {
        System.out.println(titulo + ":");
        for (Avaliacao a : bimestre.avaliacoes()) {
            System.out.printf("  %-15s %.1f%n", a.descricao() + ":", a.nota());
        }
        System.out.printf("  Média: %.2f%n", bimestre.media());
    }
}