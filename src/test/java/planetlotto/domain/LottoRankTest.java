package planetlotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LottoRankTest {

    @Test
    void 로또등수를_판별한다(){
        BasketLotto basketLotto1 = new BasketLotto(List.of(1, 2, 3, 4, 10));
        BasketLotto basketLotto3 = new BasketLotto(List.of(21, 22, 23, 24, 25));
        BasketLotto basketLotto5 = new BasketLotto(List.of(19, 22, 23, 27, 5));

        assertThat(LottoRank.judge(
                basketLotto1.checkMatchingCount(List.of(1, 2, 3, 4, 10)),
                basketLotto1.matchingValuesInMyNumbers(11)).takeRank()
        ).isEqualTo(1);

        assertThat(LottoRank.judge(
                basketLotto3.checkMatchingCount(List.of(21, 22, 13, 24, 27)),
                basketLotto3.matchingValuesInMyNumbers(25)).takeRank()
        ).isEqualTo(4);

        assertThat(LottoRank.judge(
                basketLotto5.checkMatchingCount(List.of(19, 21, 23, 24, 11)),
                basketLotto5.matchingValuesInMyNumbers(22)).takeRank()
        ).isEqualTo(5);
    }
}
