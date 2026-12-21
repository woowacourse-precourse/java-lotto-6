package lotto.domain;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.WinningLotto;

import java.util.Arrays;
import java.util.List;

public enum Rank {
    NONE(0, 0),
    FIFTH(3, 5_000),
    FOURTH(4, 50_000),
    THIRD(5, 1_500_000),
    SECOND(5, 30_000_000),
    FIRST(6, 2_000_000_000);

    private final int matchCount;
    private final int prize;

    Rank(int matchCount, int prize) {
        this.matchCount = matchCount;
        this.prize = prize;
    }


    public static Rank of(Lotto lotto, WinningLotto winningLotto) {
        int matchCount = winningLotto.matchCount(lotto);
        if (matchCount == SECOND.matchCount && winningLotto.matchBonus(lotto)) {
            return SECOND;
        }
        return Arrays.stream(values())
                .filter(rank -> rank != SECOND)
                .filter(rank -> rank.matchCount == matchCount)
                .findFirst()
                .orElse(NONE);
    }

    public int getMatchCount() {
        return matchCount;
    }

    public int getPrize() {
        return prize;
    }

    public boolean isBonusRequired() {
        return this == SECOND;
    }

    public static List<Rank> winningRanks() {
        return Arrays.stream(values())
                .filter(rank -> rank != NONE)
                .toList();
    }
}
