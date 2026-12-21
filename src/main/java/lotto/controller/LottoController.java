package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoNumbersGenerator;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.WinningLotto;
import lotto.exception.handler.RetryHandler;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {

    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    RetryHandler handler = new RetryHandler();

    public void run() {
        PurchaseAmount amount = handler.getOrRetry(this::ReadPurchaseAmount);
        Lottos lottos = IssueLottos(amount);
        WinningLotto winningLotto = getWinningLotto();
    }

    private WinningLotto getWinningLotto() {
        Lotto lotto = handler.getOrRetry(() -> new Lotto(inputView.readWinningLotto()));
        return handler.getOrRetry(() -> {
            LottoNumber BonusNumber = new LottoNumber(inputView.readBonusNumber());
            return new WinningLotto(lotto,BonusNumber);
        });
    }

    private Lottos IssueLottos(PurchaseAmount amount) {

        List<Lotto> lottos = new ArrayList<>();

        for(int i=0;i<amount.purchasableCount();i++){
            lottos.add(new Lotto(LottoNumbersGenerator.generateLottoNumber()));
        }

        outputView.printLottos(lottos);
        return new Lottos(lottos);
    }

    private PurchaseAmount ReadPurchaseAmount() {

            return new PurchaseAmount(inputView.readAmount());
    }


}
