import java.util.Scanner;

class ManufacturingController {
    private static int totalProducts = 0;

    public static String requestProduct(String product) {
        return ++totalProducts + ". Requested " + product;
    }

    public static int getNumberOfProducts() {
        return totalProducts;
    }
}

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String product = scanner.nextLine();
            System.out.println(ManufacturingController.requestProduct(product));
            System.out.println(ManufacturingController.getNumberOfProducts());
        }
    }
}
