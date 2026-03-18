package Session9;
import java.util.Scanner;

class ProductFactory {

    public static Product createProduct(int type, Scanner sc) {

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = Double.parseDouble(sc.nextLine());

        if (type == 1) {

            System.out.print("Enter Weight: ");
            double weight = Double.parseDouble(sc.nextLine());

            return new PhysicalProduct(id, name, price, weight);

        } else if (type == 2) {

            System.out.print("Enter Size (MB): ");
            double size = Double.parseDouble(sc.nextLine());

            return new DigitalProduct(id, name, price, size);
        }

        return null;
    }
}