package avaliacaoDisciplinar;

public class RegraAvaliacaoPadrao implements RegraAvaliacao {
    private static final double FREQUENCIA_MINIMA = 75.0;
    private static final double MEDIA_APROVACAO   = 6.0;
    private static final double MEDIA_RECUPERACAO = 4.0;

    @Override
    public boolean podeRecuperar(Aluno aluno) {
        double m = aluno.semestre().media();
        return aluno.frequencia() >= FREQUENCIA_MINIMA && m >= MEDIA_RECUPERACAO && m < MEDIA_APROVACAO;
    }

    @Override
    public Situacao situacaoParcial(Aluno aluno) {
        if (aluno.frequencia() < FREQUENCIA_MINIMA) return Situacao.REPROVADO;
        double m = aluno.semestre().media();
        if (m >= MEDIA_APROVACAO)   return Situacao.APROVADO;
        if (m >= MEDIA_RECUPERACAO) return Situacao.APTO_RECUPERACAO;
        return Situacao.REPROVADO;
    }

    @Override
    public double mediaFinal(Aluno aluno, double recuperacao) {
        double nMaior = Math.max(aluno.semestre().n1(), aluno.semestre().n2());
        return (nMaior + recuperacao) / 2;
    }

    @Override
    public Situacao situacaoFinal(Aluno aluno, double recuperacao) {
        if (!podeRecuperar(aluno)) return situacaoParcial(aluno);
        return mediaFinal(aluno, recuperacao) >= MEDIA_APROVACAO ? Situacao.APROVADO : Situacao.REPROVADO;
    }
}