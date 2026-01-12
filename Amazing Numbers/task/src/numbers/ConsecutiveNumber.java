package numbers;

import java.util.ArrayList;
import java.util.List;

public class ConsecutiveNumber extends Number {
    public ConsecutiveNumber(long number) {
        super(number);
    }

    @Override
    public String toString() {
        List<String> numberProps = new ArrayList<>();
        numberProps.add(isEven ? "even" : "odd");
        if (isBuzz) {
            numberProps.add("buzz");
        }
        if (isDuck) {
            numberProps.add("duck");
        }
        if (isPalindrome) {
            numberProps.add("palindromic");
        }
        if (isGapful) {
            numberProps.add("gapful");
        }

        return number + " is " + String.join(", ", numberProps);
    }
}
