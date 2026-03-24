package avaliacaoDisciplinar;

public class AvaliacaoSimples implements Avaliacao {
    private final String descricao;
    private final double nota;

    public AvaliacaoSimples(String descricao, double nota) {
        this.descricao = descricao;
        this.nota = nota;
    }

    @Override
    public double nota() { return nota; }

    @Override
    public double peso() { return 1.0; }

    @Override
    public String descricao() { return descricao; }
}