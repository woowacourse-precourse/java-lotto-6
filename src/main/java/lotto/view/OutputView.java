package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Lottos;

public final class OutputView {

    public void printLottos(Lottos lottos){
        System.out.printf("%d개를 구매했습니다.\n",lottos.size());
        for(Lotto lotto: lottos.getLottos()){
            System.out.println(lotto.getNumbers());
        }


    }
}
