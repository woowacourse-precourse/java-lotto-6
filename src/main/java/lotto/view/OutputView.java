package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;

import java.util.Map;

public final class OutputView {

    public void printLottos(Lottos lottos) {
        System.out.printf("%d개를 구매했습니다.\n", lottos.size());
        for (Lotto lotto : lottos.getLottos()) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printWinningDetails(Map<Rank, Integer> ranks) {
        System.out.println();
        System.out.println("---");
        System.out.printf("3개 일치 (5,000원) - %d개\n", ranks.getOrDefault(Rank.FIFTH, 0));
        System.out.printf("4개 일치 (50,000원) - %d개\n", ranks.getOrDefault(Rank.FOURTH, 0));
        System.out.printf("5개 일치 (1,500,000원) - %d개\n", ranks.getOrDefault(Rank.THIRD, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n", ranks.getOrDefault(Rank.SECOND, 0));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개\n", ranks.getOrDefault(Rank.FIRST, 0));
    }

    public void printProfitRate(String rate) {
        System.out.println("총 수익률은 " + rate + "입니다.");
    }
}
