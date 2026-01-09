package lotto.controller;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;

public class MainController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoGenerator lottoGenerator = new LottoGenerator();
    private final WinCountCalculator winCountCalculator = new WinCountCalculator();

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        Lottos lottos = lottoGenerator.generate(purchaseAmount / 1000);
        outputView.printLottos(lottos);
        List<Integer> winning = readWinningNumbersWithRetry();
        int bonusNumber = readBonusNumberWithRetry();
        WinningNumbers winningNumbers = new WinningNumbers(winning, bonusNumber);
        Map<Rank,Integer> ranks = winCountCalculator.calculate(lottos,winningNumbers);
        System.out.println(ranks);
    }

    private int readPurchaseAmountWithRetry(){
        while(true){
            try{
                return inputView.readPurchaseAmount();
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> readWinningNumbersWithRetry(){
        while(true){
            try{
                return inputView.readWinningNumbers();
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    private int readBonusNumberWithRetry(){
        while(true){
            try{
                return inputView.readBonusNumber();
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
