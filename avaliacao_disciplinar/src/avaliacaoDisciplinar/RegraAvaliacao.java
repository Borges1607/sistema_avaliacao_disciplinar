package avaliacaoDisciplinar;

public interface RegraAvaliacao {
    boolean podeRecuperar(Aluno aluno);
    Situacao situacaoParcial(Aluno aluno);
    double mediaFinal(Aluno aluno, double recuperacao);
    Situacao situacaoFinal(Aluno aluno, double recuperacao);
}