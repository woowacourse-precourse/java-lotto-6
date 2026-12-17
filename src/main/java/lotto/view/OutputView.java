package lotto.view;

import lotto.exception.LottoException;
import lotto.view.io.Printer;

public class OutputView {
    private final Printer printer = new Printer();

    public void printException(LottoException e) {
        printer.printMessage(e.getMessage());
    }
}
