package lotto.controller;

import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoNumber;
import lotto.domain.LottoNumbersGenerator;
import lotto.domain.lotto.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.domain.lotto.WinningLotto;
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
        PurchaseAmount amount = handler.getOrRetry(this::readPurchaseAmount);
        Lottos lottos = buyLottos(amount);
        WinningLotto winningLotto = getWinningLotto();
        LottoResult lottoResult = getResult(lottos,winningLotto);
        showResult(lottoResult, amount);
    }

    private void showResult(LottoResult lottoResult, PurchaseAmount amount) {
        outputView.printResult(lottoResult);
        outputView.printProfitRate(lottoResult.getProfitRate(amount));
    }

    private Lottos buyLottos(PurchaseAmount amount) {
        Lottos lottos = issueLottos(amount);
        outputView.printLottos(lottos.getLottos());
        return lottos;
    }

    private LottoResult getResult(Lottos lottos, WinningLotto winningLotto) {
        List<Rank> ranks = lottos.calculateResult(winningLotto);
        return new LottoResult(ranks);
    }

    private WinningLotto getWinningLotto() {
        Lotto lotto = handler.getOrRetry(() -> new Lotto(inputView.readWinningLotto()));
        return handler.getOrRetry(() -> {
            LottoNumber bonusNumber = new LottoNumber(inputView.readBonusNumber());
            return new WinningLotto(lotto, bonusNumber);
        });
    }

    private Lottos issueLottos(PurchaseAmount amount) {

        List<Lotto> lottos = new ArrayList<>();

        for(int i=0;i<amount.purchasableCount();i++){
            lottos.add(new Lotto(LottoNumbersGenerator.generateLottoNumber()));
        }

        return new Lottos(lottos);
    }

    private PurchaseAmount readPurchaseAmount() {
            return new PurchaseAmount(inputView.readAmount());
    }


}
