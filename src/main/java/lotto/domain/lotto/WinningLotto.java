package lotto.domain.lotto;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class WinningLotto {

    private final Lotto lotto;
    private final LottoNumber bonusNumber;

    public WinningLotto(Lotto lotto, LottoNumber bonusNumber) {
        validateDuplicate(lotto,bonusNumber);
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    private void validateDuplicate(Lotto lotto, LottoNumber bonusNumber) {

        if(lotto.contains(bonusNumber)){
            throw new LottoException(LottoErrorMessage.INVALID_NUMBER_DUPLICATE);
        }
    }

    public int matchCount(Lotto lotto) {
        return this.lotto.matchCount(lotto);
    }

    public boolean matchBonus(Lotto lotto) {
        return lotto.contains(bonusNumber);
    }
}
