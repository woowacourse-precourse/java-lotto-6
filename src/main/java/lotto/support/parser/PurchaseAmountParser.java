package lotto.support.parser;

public final class PurchaseAmountParser {

    private PurchaseAmountParser() {
    }

    public static int parse(String input) {
        validateNotNull(input);

        String trimmed = input.trim();
        validateNotEmpty(trimmed);

        int amount;
        try {
            amount = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자 형식이 아닙니다.");
        }

        validateNegative(amount);
        validateThousand(amount);
        return amount;


    }

    private static void validateNegative(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 음수일 수 없습니다.");
        }
    }

    private static void validateThousand(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 1,000단위로 입력해주세요.");
        }
    }

    private static void validateNotNull(String input) {
        if (input == null) {
            throw new IllegalArgumentException("[ERROR] 입력은 null일 수 없습니다.");
        }
    }

    private static void validateNotEmpty(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 입력은 빈 값일 수 없습니다.");
        }
    }
}
