package lotto.domain.lotto;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class LottoNumber {
    private final static int MINIMUM = 1;
    private final static int MAXIMUM = 45;



    private final int number;
    public LottoNumber(int number) {
        validateNumberRange(number);
        this.number = number;
    }

    public static void validateNumberRange(int number) {
        if(number<MINIMUM || number>MAXIMUM){
            throw new LottoException(LottoErrorMessage.INVALID_NUMBER_RANGE);
        }
    }

    public boolean isSameNumber(int number) {
        return this.number == number;
    }
}
