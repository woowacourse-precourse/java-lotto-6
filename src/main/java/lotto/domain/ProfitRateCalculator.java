package lotto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

public class ProfitRateCalculator {
    public String calculate(Map<Rank, Integer> ranks, long purchaseAmount) {
        long totalPrize = 0;
        for (Rank rank : ranks.keySet()) {
            totalPrize += (long) ranks.get(rank) * rank.getPrize();
        }
        if (purchaseAmount == 0) {
            return "0.0%";
        }

        BigDecimal prize = BigDecimal.valueOf(totalPrize);
        BigDecimal cost = BigDecimal.valueOf(purchaseAmount);
        BigDecimal hundred = BigDecimal.valueOf(100);

        BigDecimal rate = prize
                .divide(cost, 10, RoundingMode.HALF_UP)
                .multiply(hundred)
                .setScale(1, RoundingMode.HALF_UP);

        return rate.toPlainString() + "%";
    }

}
