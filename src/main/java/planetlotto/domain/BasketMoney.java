package planetlotto.domain;

public class BasketMoney {

   private final int coins;

    public BasketMoney(int coins) {
        validateCoin(coins);
        validateSizeZero(coins);
        this.coins = coins;
    }

    private void validateCoin(int coins) {
        if(coins%500 !=0){
         throw new IllegalArgumentException("[ERROR] 로또 1장의 가격은 500원입니다.");
        }
    }

    private void validateSizeZero(int coins) {
        if (coins <= 0) {
            throw new IllegalArgumentException("[ERROR] 금액이 0이하면 로또 금액은 없습니다.");
        }
    }

    public int piecesOfFiveHundred() {
        return coins/500;
    }
}
