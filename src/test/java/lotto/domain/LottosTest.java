package lotto.domain;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.Lottos;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottosTest {


    @ParameterizedTest
    @CsvSource({"1000, 1", "2000, 2", "8000, 8"})
    void 금액_구입만큼_로또_갯수가_같다면_정상(int money, int expectedCount) {
        PurchaseAmount amount = new PurchaseAmount(money);
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < amount.purchasableCount(); i++) {
            lottoList.add(new Lotto(LottoNumbersGenerator.generateLottoNumber()));
        }

        Lottos lottos = new Lottos(lottoList);
        assertThat(lottos.getLottos().size()).isEqualTo(expectedCount);
    }



}