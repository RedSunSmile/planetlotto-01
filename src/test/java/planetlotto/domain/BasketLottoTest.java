package planetlotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class BasketLottoTest {

    @Test
    void 로또번호는_중복될수_없습니다() {
        assertThatThrownBy(() -> new BasketLotto(List.of(1, 3, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("로또 번호는 중복될 수 없습니다.");
    }

    @Test
    void 로또번호는_5개_숫자가_아니면_에외처리한다() {
        assertThatThrownBy(() -> new BasketLotto(List.of(1, 2, 3, 4, 5, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("로또 번호는 5개 숫자여야 합니다.");
    }

    @Test
    void 로또번호가_1에서_30사이를_벗어나면_예외처리한다() {
        assertThatThrownBy(() -> new BasketLotto(List.of(1, 2, 3, 7, 33)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("로또 번호는 1부터 30 사이의 숫자여야 합니다.");
    }

    @Test
    void 로또보너스번호가_당첨로또번호와_겹치면_예외처리한다() {
        BasketLotto basketLotto = new BasketLotto(List.of(1, 2, 3, 7, 9));
        assertThatThrownBy(() -> basketLotto.validateBonusNumber(7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("당첨 번호와 겹칩니다.");
    }

    @Test
    void 로또번호로_등수별_맞는_개수를_확인한다() {
        BasketLotto basketLotto1 = new BasketLotto(List.of(1, 2, 3, 4, 10));
        BasketLotto basketLotto3 = new BasketLotto(List.of(21, 22, 23, 24, 25));
        BasketLotto basketLotto5 = new BasketLotto(List.of(19, 22, 23, 24, 5));

        assertThat(LottoRank.judge(
                basketLotto1.checkMatchingCount(List.of(1, 12, 13, 14, 5)),
                basketLotto1.matchingValuesInMyNumbers(10)).takeRank()
        ).isEqualTo(0);

        assertThat(LottoRank.judge(
                basketLotto3.checkMatchingCount(List.of(21, 22, 3, 24, 25)),
                basketLotto3.matchingValuesInMyNumbers(23)).takeRank()
        ).isEqualTo(2);

        assertThat(LottoRank.judge(
                basketLotto5.checkMatchingCount(List.of(19, 21, 23, 24, 11)),
                basketLotto5.matchingValuesInMyNumbers(22)).takeRank()
        ).isEqualTo(4);
    }
}
