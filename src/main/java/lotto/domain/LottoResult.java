package lotto.domain;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private final Map<Rank, Integer> results = new EnumMap<>(Rank.class);


    public LottoResult(List<Rank> LottoResult) {
        Arrays.stream(Rank.values())
                .filter(rank -> Rank.NONE != rank)
                .forEach(rank -> results.put(rank,0));
        LottoResult.forEach(this::add);

    }

    private void add(Rank rank) {
        if (rank != Rank.NONE) {
            results.put(rank, results.get(rank) + 1);
        }
    }

    public Map<Rank, Integer> getResults() {
        return results;
    }
}
