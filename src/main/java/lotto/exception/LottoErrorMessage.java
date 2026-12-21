package lotto.exception;

public enum LottoErrorMessage {
    INVALID_NUMBER_FORMAT("숫자만 입력할 수 있습니다."),
    INVALID_PURCHASE_FORMAT("구입 금액은 1,000으로 나눠 떨어져야 합니다."),
    INVALID_PURCHASE_POSITIVE("구입 금액은 양수여야 합니다."),
    INVALID_NUMBER_DUPLICATE("로또 번호가 중복되면 안됩니다."),
    INVALID_NUMBER_COUNT("로또 번호는 6개여야 합니다."),
    INVALID_NUMBER_RANGE("로또 번호는 1~45 이여야 합니다.");



    private final String message;
    private static final String ERROR = "[ERROR] ";

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR+message;
    }
}
