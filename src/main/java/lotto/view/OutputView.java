package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.exception.LottoException;
import lotto.view.io.Printer;

import java.util.List;

public class OutputView {
    private final Printer printer = new Printer();

    public void printException(LottoException e) {
        printer.printMessage(e.getMessage());
    }

    public void printLottos(List<Lotto> lottos) {

        printer.printMessageUsingFormat(
                OutputMessage.PRINT_LOTTOS_COUNT.getMessage(),
                lottos.size()
        );


    }
}
