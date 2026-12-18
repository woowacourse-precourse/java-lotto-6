package lotto.view.io;

import camp.nextstep.edu.missionutils.Console;
import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;


public class Reader {


    public int getInteger() {
        return parseInt(Console.readLine());
    }

    private int parseInt(String s) {
        try{
            return Integer.parseInt(s);
        } catch (NumberFormatException e){
            throw new LottoException(LottoErrorMessage.INVALID_NUMBER_FORMAT);
        }
    }
}
