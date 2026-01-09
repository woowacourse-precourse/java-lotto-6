package lotto.support.parser;

public final class BonusNumberParser {

    private BonusNumberParser() {
    }

    public static int parse(String input) {
        validateNotNull(input);

        String trimmed = input.trim();
        validateNotEmpty(trimmed);

        int bonus;
        try {
            bonus = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자 형식이 아닙니다.");
        }
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 숫자는 1에서 45 사이여야 합니다.");
        }
        return bonus;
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
