package lotto.domain.lotto;

import lotto.domain.Rank;

import java.util.List;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = List.copyOf(lottos);
    }

    public List<Lotto> getLottos() {
        return List.copyOf(lottos);
    }

    public List<Rank> calculateResult(WinningLotto winningLotto) {
        return lottos.stream()
                .map(lotto -> Rank.of(lotto,winningLotto))
                .toList();
    }
}
