package avaliacaoDisciplinar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RegraAvaliacao regra = new RegraAvaliacaoPadrao();
        Scanner sc = new Scanner(System.in);

        Aluno aluno = EntradaDados.lerAluno(sc);
        Exibicao.exibirAluno(aluno, regra);
        Exibicao.exibirRecuperacaoSeApto(aluno, regra, sc);
    }
}