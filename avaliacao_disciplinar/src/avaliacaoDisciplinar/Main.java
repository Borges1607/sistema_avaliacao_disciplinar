package avaliacaoDisciplinar;

public class Main {
    public static void main(String[] args) {
        RegraAvaliacao regra = new RegraAvaliacaoPadrao();

        // Aluno aprovado diretamente
        Bimestre b1 = new BimestreSimples();
        b1.adicionar(new AvaliacaoSimples("Prova 1", 7.0));
        b1.adicionar(new AvaliacaoSimples("Trabalho 1", 8.0));

        Bimestre b2 = new BimestreSimples();
        b2.adicionar(new AvaliacaoSimples("Prova 2", 6.5));
        b2.adicionar(new AvaliacaoSimples("Trabalho 2", 7.0));

        Aluno joao = new AlunoSimples("João", new SemestreSimples(b1, b2), 90.0);
        exibir(joao, regra);

        System.out.println();

        // Aluno apto à recuperação
        Bimestre b3 = new BimestreSimples();
        b3.adicionar(new AvaliacaoSimples("Prova 1", 4.0));
        b3.adicionar(new AvaliacaoSimples("Trabalho 1", 5.0));

        Bimestre b4 = new BimestreSimples();
        b4.adicionar(new AvaliacaoSimples("Prova 2", 6.0));
        b4.adicionar(new AvaliacaoSimples("Trabalho 2", 5.0));

        Aluno maria = new AlunoSimples("Maria", new SemestreSimples(b3, b4), 80.0);
        exibir(maria, regra);
        if (regra.podeRecuperar(maria)) {
            double recuperacao = 8.0;
            System.out.printf("Nota de recuperação: %.1f%n", recuperacao);
            System.out.printf("Média final:         %.2f%n", regra.mediaFinal(maria, recuperacao));
            System.out.println("Situação final:      " + regra.situacaoFinal(maria, recuperacao));
        }

        System.out.println();

        // Aluno reprovado por frequência
        Bimestre b5 = new BimestreSimples();
        b5.adicionar(new AvaliacaoSimples("Prova 1", 7.0));
        b5.adicionar(new AvaliacaoSimples("Trabalho 1", 8.0));

        Bimestre b6 = new BimestreSimples();
        b6.adicionar(new AvaliacaoSimples("Prova 2", 7.0));
        b6.adicionar(new AvaliacaoSimples("Trabalho 2", 8.0));

        Aluno pedro = new AlunoSimples("Pedro", new SemestreSimples(b5, b6), 60.0);
        exibir(pedro, regra);
    }

    static void exibir(Aluno aluno, RegraAvaliacao regra) {
        System.out.println("=== " + aluno.nome() + " ===");
        exibirBimestre("1º Bimestre", aluno.semestre().primeiroBimestre());
        exibirBimestre("2º Bimestre", aluno.semestre().segundoBimestre());
        System.out.printf("Média semestre:   %.2f%n", aluno.semestre().media());
        System.out.printf("Frequência:       %.1f%%%n", aluno.frequencia());
        System.out.println("Situação parcial: " + regra.situacaoParcial(aluno));
    }

    static void exibirBimestre(String titulo, Bimestre bimestre) {
        System.out.println(titulo + ":");
        for (Avaliacao a : bimestre.avaliacoes()) {
            System.out.printf("  %-15s %.1f%n", a.descricao() + ":", a.nota());
        }
        System.out.printf("  Média: %.2f%n", bimestre.media());
    }
}