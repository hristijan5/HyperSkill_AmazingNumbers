package numbers;

public class Number {

    private final int number;
    boolean isEven;
    boolean isOdd;
    boolean isBuzz;
    boolean isDuck;

    public Number(int number) {
        this.number = number;
        isEven = this.number % 2 == 0;
        isOdd = !isEven;
        isBuzz = isBuzz(this.number);
        isDuck = isDuck(this.number);
    }

    private boolean isDuck(int number) {
        return Integer.toString(number).contains("0");
    }

    private boolean isBuzz(int number) {
        if (number % 7 == 0 && number % 10 == 7) {
            return true;
        } else if (number % 7 == 0) {
            return true;
        } else return number % 10 == 7;
    }

    @Override
    public String toString() {
        return "Properties of " + this.number + "\n" +
                "even: " + isEven + "\n" +
                "odd: " + isOdd + "\n" +
                "buzz: " + isBuzz + "\n" +
                "duck: " + isDuck + ".";
    }
}
