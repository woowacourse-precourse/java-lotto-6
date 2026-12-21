package lotto.domain;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class PurchaseAmount {

    private final int LOTTO_PRICE = 1_000;
    private final int amount;

    public PurchaseAmount(int amount) {
        validPurchaseFormat(amount);
        this.amount = amount;
    }

    private void validPurchaseFormat(int amount) {

        if(amount<=0){
            throw new LottoException(LottoErrorMessage.INVALID_PURCHASE_POSITIVE);
        }
        if(amount%LOTTO_PRICE != 0 ){
            throw new LottoException(LottoErrorMessage.INVALID_PURCHASE_FORMAT);
        }


    }

    public int purchasableCount(){
        return amount/LOTTO_PRICE;
    }

    public int getAmount() {
        return amount;
    }
}
