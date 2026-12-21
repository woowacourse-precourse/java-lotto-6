package lotto.view;

import lotto.domain.Lottos;
import lotto.exception.LottoException;
import lotto.view.io.Printer;

public class OutputView {
    private final Printer printer = new Printer();

    public void printException(LottoException e) {
        printer.printMessage(e.getMessage());
    }

    public void printLottos(Lottos lottos) {
        String format = OutputMessage.PRINT_LOTTOS_COUNT.getMessage();
        printer.printMessageUsingFormat(format,lottos.getLottosCount());





    }
}
