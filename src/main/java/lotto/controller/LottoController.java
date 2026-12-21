package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.exception.handler.RetryHandler;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    RetryHandler handler = new RetryHandler();

    public void run() {
        PurchaseAmount amount = handler.getOrRetry(this::ReadPurchaseAmount);
        Lottos lottos = IssueLottos(amount);
    }

    private Lottos IssueLottos(PurchaseAmount amount) {
        Lottos lottos = new Lottos(amount);
        outputView.printLottos(lottos);
        return lottos;
    }

    private PurchaseAmount ReadPurchaseAmount() {

            return new PurchaseAmount(inputView.readAmount());
    }


}
