package avaliacaoDisciplinar;

import java.util.List;

public interface Bimestre {
    void adicionar(Avaliacao avaliacao);
    double media();
    List<Avaliacao> avaliacoes();
}