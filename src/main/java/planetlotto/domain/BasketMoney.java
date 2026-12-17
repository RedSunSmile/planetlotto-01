package planetlotto.domain;

public class BasketMoney {

    private final int coins;
    private static final int LOTTO_PRICE = 500;

    public BasketMoney(int coins) {
        validateCoin(coins);
        validateSizeZero(coins);
        this.coins = coins;
    }

    private void validateCoin(int coins) {
        if (coins % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("로또 1장의 가격은 500원입니다.");
        }
    }

    private void validateSizeZero(int coins) {
        if (coins <= 0) {
            throw new IllegalArgumentException("금액이 0이하면 로또 금액은 없습니다.");
        }
    }

    public int piecesOfFiveHundred() {
        return coins / LOTTO_PRICE;
    }
}
