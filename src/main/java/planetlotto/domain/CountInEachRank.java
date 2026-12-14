package planetlotto.domain;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CountInEachRank {

    public Map<Integer, Integer> checkCountInEachRank(List<BasketLotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (BasketLotto lotto : lottos) {
            int rank = LottoRank.judge(lotto.checkMatchingCount(winningNumbers), lotto.matchingValuesInMyNumbers(bonusNumber)).takeRank();
            counts.put(rank, counts.getOrDefault(rank, 0) + 1);

        }
        return counts;
    }
}
