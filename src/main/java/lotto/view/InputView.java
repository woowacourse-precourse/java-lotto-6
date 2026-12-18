package lotto.view;

import lotto.view.io.Printer;
import lotto.view.io.Reader;

public class InputView {
    private final Printer printer = new Printer();
    private final Reader reader = new Reader();

    public int readAmount() {
        printer.printMessage(OutputMessage.READ_PURCHASE_AMOUNT);
        return reader.getInteger();
    }
}
