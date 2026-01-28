import java.util.Scanner;

public class Main { // 3.6 Always use 'Main' as class name

    // 3.0 No method main code here, user write their own
    private static int factorialOfNumber(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorialOfNumber(n - 1);
    }

    public static void main(String[] args) {
        // 3.2 Create a Scanner object
        Scanner scanner = new Scanner(System.in);

        // TODO: 1. Ask user for an integer 'n' using scanner.nextInt()
        int n = scanner.nextInt();
        // TODO: 2. Print the factorial of 'n'
        System.out.println(factorialOfNumber(n));
        scanner.close(); // Always close the scanner when done
    }

}
