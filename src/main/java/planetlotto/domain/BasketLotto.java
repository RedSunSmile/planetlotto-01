package planetlotto.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BasketLotto {
    private final List<Integer> numbers;

    public BasketLotto(List<Integer> numbers) {
        validateSize(numbers);
        validateRange(numbers);
        validateDuplicate(numbers);
        this.numbers = numbers;
    }

    private void validateDuplicate(List<Integer> numbers) {
        Set<Integer> values = new HashSet<>(numbers);
        if (values.size() != numbers.size()) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
        }
    }

    private void validateRange(List<Integer> numbers) {
        for (int number : numbers) {
            if (number < 1 || number > 30) {
                throw new IllegalArgumentException("로또 번호는 1부터 30 사이의 숫자여야 합니다.");
            }
        }
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 5) {
            throw new IllegalArgumentException("로또 번호는 중복되지 않는 5개 숫자여야 합니다.");
        }
    }

}
