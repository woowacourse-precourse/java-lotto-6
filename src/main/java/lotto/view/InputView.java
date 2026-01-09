package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.support.parser.BonusNumberParser;
import lotto.support.parser.PurchaseAmountParser;
import lotto.support.parser.WinningNumberParser;

import java.util.List;

public final class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return PurchaseAmountParser.parse(input);
    }

    public List<Integer> readWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        return WinningNumberParser.parse(input);
    }

    public int readBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        return BonusNumberParser.parse(input);
    }

}
