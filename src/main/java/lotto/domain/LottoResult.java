package lotto.domain;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    public static final double PERCENT = 100.0;
    private final Map<Rank, Integer> results = new EnumMap<>(Rank.class);


    public LottoResult(List<Rank> lottoResult) {
        Arrays.stream(Rank.values())
                .filter(rank -> Rank.NONE != rank)
                .forEach(rank -> results.put(rank,0));
        lottoResult.forEach(this::add);

    }

    private void add(Rank rank) {
        if (rank != Rank.NONE) {
            results.put(rank, results.get(rank) + 1);
        }
    }

    public int countOf(Rank rank) {
        return results.get(rank);
    }

    public double getProfitRate(PurchaseAmount amount){
        long totalPrize = results.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize()* entry.getValue())
                .sum();

        return (totalPrize*PERCENT)/amount.getAmount() ;
    }
}
