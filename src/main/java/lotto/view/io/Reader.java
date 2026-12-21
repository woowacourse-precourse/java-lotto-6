package lotto.view.io;

import camp.nextstep.edu.missionutils.Console;
import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

import java.util.Arrays;
import java.util.List;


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

    public List<Integer> getIntegers(String delimiter) {
        String input = Console.readLine();
        String[] inputs = input.split(delimiter, -1);
        return Arrays.stream(inputs)
                .map(this::parseInt)
                .toList();

    }
}
