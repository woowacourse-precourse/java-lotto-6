package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(PurchaseAmount amount) {
        List<Lotto> lottos = new ArrayList<>();

        for(int i=0;i<amount.purchasableCount();i++){
            lottos.add(new Lotto(LottoNumbersGenerator.generateLottoNumber()));
        }

        this.lottos = lottos;
    }

    public List<Lotto> getLottos() {
        return List.copyOf(lottos);
    }

    public int getLottosCount() {
        return lottos.size();
    }
}
