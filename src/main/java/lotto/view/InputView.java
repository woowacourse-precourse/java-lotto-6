package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.support.parser.PurchaseAmountParser;

public final class InputView {

    public int readPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        return PurchaseAmountParser.parse(input);
    }


}
