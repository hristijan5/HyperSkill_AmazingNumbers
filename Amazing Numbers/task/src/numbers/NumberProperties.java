package numbers;

public enum NumberProperties {
    BUZZ("buzz", false),
    DUCK("duck", false),
    EVEN("even", false),
    ODD("odd", false),
    PALINDROMIC("palindromic", false),
    GAPFUL("gapful", false),
    SPY("spy", false);

    private final String property;
    private boolean isProperty = false;

    NumberProperties(String property, boolean isProperty) {
        this.property = property;
        this.isProperty = isProperty;
    }

    public void setProperty(boolean isActive) {
        this.isProperty = isActive;
    }

    public boolean isActive() {
        return isProperty;
    }

    public String getProperty() {
        return property;
    }

}
