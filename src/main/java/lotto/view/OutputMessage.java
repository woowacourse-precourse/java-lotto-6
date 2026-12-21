package lotto.view;

public enum OutputMessage {

    READ_PURCHASE_AMOUNT("구입금액을 입력해 주세요."),
    PRINT_LOTTOS_COUNT("%d개를 구매했습니다."),
    READ_WINNING_LOTTO("당첨 번호를 입력해 주세요."),
    READ_BONUS_NUMBER("보너스 번호를 입력해 주세요."),
    PRINT_RESULT_MESSAGE("당첨 통계\n---"),
    PRINT_RESULT_LOTTO("%d개 일치 (%,d원) - %d개"),
    PRINT_RESULT_BONUS_LOTTO("%d개 일치, 보너스 볼 일치 (%,d원) - %d개"),
    PRINT_PROFIT_RATE("총 수익률은 %,.1f%%입니다.");

    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
