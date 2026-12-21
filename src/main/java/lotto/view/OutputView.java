package lotto.view;

import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.domain.lotto.Lotto;
import lotto.exception.LottoException;
import lotto.view.io.Printer;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    private final Printer printer = new Printer();

    public void newLine() {
        printer.printMessage("");
    }

    public void printException(LottoException e) {
        printer.printMessage(e.getMessage());
    }

    public void printLottos(List<Lotto> lottos) {
        printer.printMessageUsingFormat(
                OutputMessage.PRINT_LOTTOS_COUNT.getMessage(),
                lottos.size()
        );

        lottos.stream()
                .map(this::getLottoString)
                .forEach(lottoString -> printer.printMessageUsingFormat("[%s]",lottoString));
        newLine();
    }

    private String getLottoString(Lotto lotto) {
        return lotto.getNumbers().stream()
                .map(Object::toString)
                .collect(Collectors.joining(", "));

    }

    public void printResult(LottoResult lottoResult) {
        printer.printMessage(OutputMessage.PRINT_RESULT_MESSAGE);

        for(Rank rank : lottoResult.getResults().keySet()){
            OutputMessage message = OutputMessage.PRINT_RESULT_LOTTO;
            if (rank.isBonusRequired()) {
                message = OutputMessage.PRINT_RESULT_BONUS_LOTTO;
            }
            printer.printMessageUsingFormat(
                    message.getMessage(),
                    rank.getMatchCount(),
                    rank.getPrize(),
                    lottoResult.getResults().get(rank));
        }

    }

    public void printProfitRate(double profitRate) {
        printer.printMessageUsingFormat(
                OutputMessage.PRINT_PROFIT_RATE.getMessage(),
                profitRate);

    }
}
