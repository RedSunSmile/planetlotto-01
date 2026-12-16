package planetlotto.domain;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class GeneratorLottoNumberTest {
    @Test
    void 각각의_로또번호는_1에서_30범위이고_5개의_숫자이다() {
        GeneratorLottoNumber generatorLottoNumber = new GeneratorLottoNumber();

        assertThat(generatorLottoNumber.generate())
                .hasSize(5)
                .allMatch(number -> number >= 1 && number <= 30);
    }

    @Test
    void 각각의_로또숫자를_만든다(){
       GeneratorLottoNumber generatorLottoNumber=new GeneratorLottoNumber();
       List<BasketLotto> lottos=generatorLottoNumber.makeLottoOfPieces(3);
       assertThat(lottos).hasSize(3);
    }
}
