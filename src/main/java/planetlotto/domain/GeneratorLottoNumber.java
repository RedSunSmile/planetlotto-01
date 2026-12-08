package planetlotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class GeneratorLottoNumber {

    public List<Integer> generate() {
        return Randoms.pickUniqueNumbersInRange(1, 30, 5);
    }


}
