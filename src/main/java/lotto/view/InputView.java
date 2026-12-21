package lotto.view;

import lotto.view.io.Printer;
import lotto.view.io.Reader;

import java.util.List;

public class InputView {

    private final static String DELIMITER = ",";
    private final Printer printer = new Printer();
    private final Reader reader = new Reader();

    public int readAmount() {
        printer.printMessage(OutputMessage.READ_PURCHASE_AMOUNT);
        return reader.getInteger();
    }

    public List<Integer> readWinningLotto() {
        printer.printMessage(OutputMessage.READ_WINNING_LOTTO);
        return reader.getIntegers(DELIMITER);
    }

    public int readBonusNumber() {
        printer.printMessage(OutputMessage.READ_BONUS_NUMBER);
        return reader.getInteger();
    }
}
