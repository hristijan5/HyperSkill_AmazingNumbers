import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numberOfElements = scanner.nextInt();
        int sum = 0;
        for (int i = 0; i < numberOfElements; i++) {
            int element = scanner.nextInt();
            if (element % 6 == 0) {
                sum += element;
            }
        }
        System.out.println(sum);
        scanner.close();
    }
}
