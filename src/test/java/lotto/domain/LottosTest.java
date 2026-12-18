package lotto.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottosTest {


    @ParameterizedTest
    @CsvSource({"1000, 1", "2000, 2", "8000, 8"})
    void 금액_구입만큼_로또_갯수가_같다면_정상(int money, int expectedCount) {

        Lottos lottos = new Lottos(new PurchaseAmount(money));
        assertThat(lottos.getLottos().size()).isEqualTo(expectedCount);
    }



}