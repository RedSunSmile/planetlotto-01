package planetlotto.domain;

import java.util.Arrays;

public enum LottoRank {
    FIRST(1, 5, false),
    SECOND(2, 4, true),
    THIRD(3, 4, false),
    FOURTH(4, 3, true),
    FIFTH(5, 2, true),
    NONE(0, 0, false);
    private final int rank;
    private final int matchCount;
    private final boolean bonus;

    LottoRank(int rank, int matchCount, boolean bonus) {
        this.rank = rank;
        this.matchCount = matchCount;
        this.bonus = bonus;
    }

    public static LottoRank judge(int matchCount, boolean bonusMatch) {
        return Arrays.stream(values())
                .filter(rank -> rank.matchCount == matchCount &&
                        rank.bonus == bonusMatch)
                .findFirst()
                .orElse(NONE);

    }

    public int takeRank() {
        return rank;
    }
}
