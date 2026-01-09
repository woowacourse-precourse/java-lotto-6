package lotto.support.parser;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class WinningNumberParser {

    private WinningNumberParser() {
    }

    public static List<Integer> parse(String input) {
        validateNotNull(input);

        String trimmed = input.trim();
        validateNotEmpty(trimmed);

        String[] tokens = trimmed.split(",");

        List<Integer> result = getIntegers(tokens);
        validateSize(result);
        validateDuplicate(result);

        return result;
    }

    private static void validateDuplicate(List<Integer> result) {
        Set<Integer> set = new HashSet<>(result);
        if (set.size() != result.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨번호에 중복되는 숫자가 있습니다.");
        }
    }

    private static void validateSize(List<Integer> result) {
        if (result.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private static List<Integer> getIntegers(String[] tokens) {
        List<Integer> result = new ArrayList<>();
        for (String token : tokens) {
            String value = token.trim();
            if (value.isEmpty()) {
                throw new IllegalArgumentException("[ERROR] 잘못된 형식의 입력입니다.");
            }

            int number;
            try {
                number = Integer.parseInt(value);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 숫자가 아닌 값이 포함되어 있습니다.");
            }
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호의 숫자 범위는 1~45까지입니다.");
            }
            result.add(number);
        }
        return result;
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
