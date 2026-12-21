package lotto.domain;

import lotto.exception.LottoException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class LottoNumberTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 46})
    void 보너스_번호가_1부터_45_밖이면_예외(int bonusNumber) {


        assertThatThrownBy(() -> new LottoNumber(bonusNumber))
                .isInstanceOf(LottoException.class);
    }

}