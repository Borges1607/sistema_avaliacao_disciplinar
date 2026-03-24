package avaliacaoDisciplinar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BimestreSimples implements Bimestre {
    private final List<Avaliacao> avaliacoes = new ArrayList<>();

    @Override
    public void adicionar(Avaliacao avaliacao) {
        avaliacoes.add(avaliacao);
    }

    @Override
    public double media() {
        if (avaliacoes.isEmpty()) return 0;
        double somaPonderada = 0;
        double somaPesos = 0;
        for (Avaliacao a : avaliacoes) {
            somaPonderada += a.nota() * a.peso();
            somaPesos += a.peso();
        }
        return somaPonderada / somaPesos;
    }

    @Override
    public List<Avaliacao> avaliacoes() {
        return Collections.unmodifiableList(avaliacoes);
    }
}