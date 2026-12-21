package lotto.domain.lotto;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

import java.util.HashSet;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers.stream()
                .sorted()
                .toList();
    }

    private void validate(List<Integer> numbers) {
        validateDuplicate(numbers);
        validateNumbersCount(numbers);
        validateNumberRage(numbers);
    }

    private void validateNumberRage(List<Integer> numbers) {
        for (Integer number : numbers) {
            LottoNumber.validateNumberRange(number);
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        if(new HashSet<>(numbers).size() != numbers.size()){
            throw new LottoException(LottoErrorMessage.INVALID_NUMBER_DUPLICATE);
        }
    }

    private void validateNumbersCount(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new LottoException(LottoErrorMessage.INVALID_NUMBER_COUNT);
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public boolean contains(LottoNumber bonusNumber) {
        return numbers.stream()
                .anyMatch(bonusNumber::isSameNumber);
    }

    public boolean contains(int number) {
        return numbers.contains(number);
    }

    public int matchCount(Lotto other) {
        return (int) numbers.stream()
                .filter(other::contains)
                .count();
    }


    // TODO: 추가 기능 구현
}
