package lotto.controller;

import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class MainController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();


    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        List<Integer> winningNumbers = readWinningNumbersWithRetry();
        int bonusNumber = readBonusNumberWithRetry();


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
