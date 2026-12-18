package lotto.view.io;

import lotto.view.OutputMessage;

public class Printer {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printMessage(OutputMessage outputMessage) {
        printMessage(outputMessage.getMessage());
    }
}
