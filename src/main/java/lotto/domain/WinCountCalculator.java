package lotto.domain;

import java.util.*;

public class WinCountCalculator {
    Map<Rank, Integer> ranks;

    public Map<Rank, Integer> calculate(Lottos lottos, WinningNumbers winningNumbers) {
        List<Integer> winning = winningNumbers.getNumbers();
        Map<Rank, Integer> ranks = new EnumMap<>(Rank.class);

        for (Lotto lotto : lottos.getLottos()) {
            List<Integer> lott = lotto.getNumbers();
            Set<Integer> intersection = new HashSet<>(winning);
            intersection.retainAll(lott);
            int matchCount = intersection.size();
            boolean isBonus = lott.contains(winningNumbers.getBonusNum());
            Rank rank = Rank.of(matchCount, isBonus);
            ranks.put(rank, ranks.getOrDefault(rank, 0) + 1);
        }
        return ranks;
    }

}
