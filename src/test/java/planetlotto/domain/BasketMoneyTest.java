package planetlotto.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class BasketMoneyTest {

    @Test
    void 로또_1장의_가격이_500원이_아니라면_예외처리한다() {
        assertThatThrownBy(() -> new BasketMoney(600))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("로또 1장의 가격은 500원입니다.");
    }

    @Test
    void 로또금액이_0이라면_예외처리한다() {
        assertThatThrownBy(() -> new BasketMoney(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("금액이 0이하면 로또 금액은 없습니다.");
    }

    @Test
    void 로또한장의_가격이_500으로_나누어_떨어지면_로또가_몇장인지_알수_있다() {
        BasketMoney basketMoney = new BasketMoney(1000);
        BasketMoney basketMoney1 = new BasketMoney(2000);
        assertThat(basketMoney.piecesOfFiveHundred()).isEqualTo(2);
        assertThat(basketMoney1.piecesOfFiveHundred()).isEqualTo(4);
    }
}



