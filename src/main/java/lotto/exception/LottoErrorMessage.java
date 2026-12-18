package lotto.exception;

public enum LottoErrorMessage {
    INVALID_NUMBER_FORMAT("숫자만 입력할 수 있습니다.");



    private final String message;
    private static final String ERROR = "[ERROR] ";

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR+message;
    }
}
