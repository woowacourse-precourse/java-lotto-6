package lotto.controller;

import lotto.view.InputView;
import lotto.view.OutputView;

public class MainController {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();


    public void run() {
        int purchaseAmount = readPurchaseAmountWithRetry();
        System.out.println(purchaseAmount);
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
}
