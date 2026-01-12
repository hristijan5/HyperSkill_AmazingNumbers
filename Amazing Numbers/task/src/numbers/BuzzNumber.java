package numbers;

public enum BuzzNumber {
    DIVISIBLE_BY_7("is divisible by 7."),
    ENDS_WITH_7("ends with 7."),
    DIVISIBLE_BY_7_AND_ENDS_WITH_7("is divisible by 7 and ends with 7."),
    NOT_BUZZ("is neither divisible by 7 nor does it end with 7.");

    private final String explanation;

    BuzzNumber(String explanation) {
        this.explanation = explanation;
    }

    public String getExplanation(int number) {
        return number + " " + explanation;
    }
}
