package planetlotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class GeneratorLottoNumber {

    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(LottoNumberRule.MIN_NUMBER, LottoNumberRule.MAX_NUMBER, LottoNumberRule.LOTTO_SIZE);
    }

    public List<BasketLotto> makeLottoOfPieces(int count) {
        List<BasketLotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> pick = generate();
            BasketLotto basketLotto = new BasketLotto(pick);
            lottos.add(basketLotto);
        }
        return lottos;
    }

}
