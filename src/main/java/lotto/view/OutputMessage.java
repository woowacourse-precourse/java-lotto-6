package lotto.view;

public enum OutputMessage {

    READ_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    PRINT_LOTTOS_COUNT("%d개를 구매했습니다.");

    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
