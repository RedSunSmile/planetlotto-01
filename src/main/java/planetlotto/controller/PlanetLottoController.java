package planetlotto.controller;

import planetlotto.domain.BasketLotto;
import planetlotto.domain.BasketMoney;
import planetlotto.domain.CountInEachRank;
import planetlotto.domain.GeneratorLottoNumber;
import planetlotto.view.InputView;
import planetlotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PlanetLottoController {

    public void run() {
        BasketMoney basketMoney = retryPurchasedAmount();
        List<BasketLotto> lottos = takeBasketLotto(basketMoney);

        BasketLotto winningLotto = retryWinningLotto();
        int bonus = retryBonusNumber(winningLotto);

        rankResult(lottos, winningLotto, bonus);
    }

    private void rankResult(List<BasketLotto> lottos, BasketLotto winningLotto, int bonus) {
        CountInEachRank countInEachRank = new CountInEachRank();
        Map<Integer, Integer> countRank =
                countInEachRank.checkCountInEachRank(lottos, winningLotto.takeNumbers(), bonus);
        OutputView.printResult(countRank);
    }

    private List<BasketLotto> takeBasketLotto(BasketMoney basketMoney) {
        int counts = basketMoney.piecesOfFiveHundred();
        GeneratorLottoNumber generatorLottoNumber = new GeneratorLottoNumber();
        List<BasketLotto> lottos = generatorLottoNumber.makeLottoOfPieces(counts);
        List<List<Integer>> numbers = new ArrayList<>();
        for (BasketLotto lotto : lottos) {
            numbers.add(lotto.takeNumbers());
        }
        OutputView.printPurchasedLottosByLine(numbers);
        return lottos;
    }

    private BasketMoney retryPurchasedAmount() {
        while (true) {
            try {
                return new BasketMoney(InputView.askAmount());
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private BasketLotto retryWinningLotto() {
        while (true) {
            try {
                return new BasketLotto(InputView.askWinningLotto());
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

    private int retryBonusNumber(BasketLotto winningLotto) {
        while (true) {
            try {
                int bonus = InputView.askBonusNumber();
                winningLotto.validateBonusNumber(bonus);
                return bonus;
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }

}
