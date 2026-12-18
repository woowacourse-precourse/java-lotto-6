package lotto.controller;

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
    }

    private PurchaseAmount ReadPurchaseAmount() {

            return new PurchaseAmount(inputView.readAmount());
    }


}
