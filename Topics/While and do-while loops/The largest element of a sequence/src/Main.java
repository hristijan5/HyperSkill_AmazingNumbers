import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int largestNumber = Integer.MIN_VALUE;
        while (scanner.hasNextInt()) {
            largestNumber = Math.max(largestNumber, scanner.nextInt());
        }
        System.out.println(largestNumber);
        scanner.close();
    }
}
