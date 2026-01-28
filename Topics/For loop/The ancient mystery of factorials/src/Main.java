class MyMath {
    static int custom_factorial(int number) {
        if (number == 0) {
            return 1;
        }
        return number * custom_factorial(number - 1);
    }

    public static void main(String[] args) {
        int number = 5;
        int result = custom_factorial(number);
        System.out.println("Factorial of " + number + " is " + result);
    }
}
