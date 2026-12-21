package lotto.exception.handler;

import lotto.exception.LottoException;
import lotto.view.OutputView;

import java.util.function.Supplier;

public class RetryHandler {

    OutputView outputView = new OutputView();

    public <T> T getOrRetry(Supplier<T> supplier){

        while(true){
            try {
                return supplier.get();
            } catch (LottoException e){
                outputView.printException(e);
            } finally {
                outputView.newLine();
            }
        }

    }
}
