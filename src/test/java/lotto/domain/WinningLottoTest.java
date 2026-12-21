package lotto.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
class WinningLottoTest {

    private final Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @Test
    void 보너스_번호가_당첨_번호와_다르면_정상() {
        LottoNumber lottoNumber = new LottoNumber(7);
        assertThatCode(() -> new WinningLotto(lotto, lottoNumber))
                .doesNotThrowAnyException();
    }

    @Test
    void 보너스_번호가_당첨_번호와_중복되면_예외() {
        LottoNumber lottoNumber = new LottoNumber(6);

        assertThatThrownBy(() -> new WinningLotto(lotto, lottoNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void 보너스_번호가_1부터_45_밖이면_예외(int bonusNumber) {
        LottoNumber lottoNumber = new LottoNumber(bonusNumber);

        assertThatThrownBy(() -> new WinningLotto(lotto, lottoNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

}