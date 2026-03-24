package avaliacaoDisciplinar;

public class SemestreSimples implements Semestre {
    private final Bimestre primeiroBimestre;
    private final Bimestre segundoBimestre;

    public SemestreSimples(Bimestre primeiroBimestre, Bimestre segundoBimestre) {
        this.primeiroBimestre = primeiroBimestre;
        this.segundoBimestre = segundoBimestre;
    }

    @Override
    public Bimestre primeiroBimestre() { return primeiroBimestre; }

    @Override
    public Bimestre segundoBimestre() { return segundoBimestre; }

    @Override
    public double n1() { return primeiroBimestre.media(); }

    @Override
    public double n2() { return segundoBimestre.media(); }

    @Override
    public double media() { return (n1() + n2()) / 2; }
}