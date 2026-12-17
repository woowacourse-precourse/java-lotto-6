package lotto.exception;

public enum LottoErrorMessage {
    ;
    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
