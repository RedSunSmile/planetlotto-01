package planetlotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CountInEachRankTest {

    @Test
    void 각각의_등수에_대한_개수_세기는_로또번호와_맞는_개수로_확인한다() {
        CountInEachRank countInEachRank = new CountInEachRank();
        assertThat(countInEachRank.checkCountInEachRank(List.of(new BasketLotto(List.of(1, 3, 5, 7, 10))),
                List.of(3, 5, 18, 29, 30), 8)).containsEntry(0, 1);

        assertThat(countInEachRank.checkCountInEachRank(List.of(
                        new BasketLotto(List.of(4, 5, 8, 10, 15)),
                        new BasketLotto(List.of(4, 5, 8, 10, 30))
                ),
                List.of(4, 5, 10, 15, 30), 8)).containsEntry(2, 2);

        assertThat(countInEachRank.checkCountInEachRank(List.of(
                        new BasketLotto(List.of(4, 5, 8, 10, 15)),
                        new BasketLotto(List.of(4, 5, 8, 19, 30))
                ),
                List.of(4, 5, 10, 15, 30), 8)).containsEntry(2, 1).containsEntry(4, 1);
    }
}
