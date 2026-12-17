package lotto.exception;

public class LottoException extends IllegalArgumentException {
    public LottoException(LottoErrorMessage message) {
        super(message.getMessage());
    }
}
