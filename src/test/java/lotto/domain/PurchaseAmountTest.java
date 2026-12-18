package lotto.domain;

import lotto.exception.LottoException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class PurchaseAmountTest {


    @Test
    void 금액이_1000_단위로_나눠진다면_통과(){
        assertThatCode(()-> new PurchaseAmount(5000))
                .doesNotThrowAnyException();
    }

    @Test
    void 금액이_1000_단위로_나눠지지_않는다면_예외(){
        assertThatThrownBy(()-> new PurchaseAmount(500))
                .isInstanceOf(LottoException.class);
    }
}