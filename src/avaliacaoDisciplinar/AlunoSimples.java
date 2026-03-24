package avaliacaoDisciplinar;

public class AlunoSimples implements Aluno {
    private final String nome;
    private final Semestre semestre;
    private final double frequencia; // percentual: 0.0 a 100.0

    public AlunoSimples(String nome, Semestre semestre, double frequencia) {
        this.nome = nome;
        this.semestre = semestre;
        this.frequencia = frequencia;
    }

    @Override
    public String nome() { return nome; }

    @Override
    public Semestre semestre() { return semestre; }

    @Override
    public double frequencia() { return frequencia; }
}