package lotto.domain;

import java.util.*;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = toSortedUnmodifiable(numbers);
    }

    private void validate(List<Integer> numbers) {
        if(numbers == null){
            throw new IllegalArgumentException("[ERROR] 로또 번호 목록이 null일 수 없다.");
        }

        if (numbers.size() != 6) {
            throw new IllegalArgumentException();
        }
        for(Integer n : numbers){
            if (n<1 || n>45){
                throw new IllegalArgumentException("[ERROR] 로또 번호의 숫자 범위는 1~45까지입니다.");
            }
        }

        Set<Integer> set = new HashSet<>(numbers);
        if(set.size()!=numbers.size()){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없다.");
        }

    }


    private List<Integer> toSortedUnmodifiable(List<Integer> numbers){
        List<Integer> copy = new ArrayList<>(numbers);
        Collections.sort(copy);
        return Collections.unmodifiableList(copy);
    }

    public List<Integer> getNumbers(){
        return numbers;
    }

    // TODO: 추가 기능 구현
}
