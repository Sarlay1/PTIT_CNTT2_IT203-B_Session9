
package Session9;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true) {

            System.out.println("\n------------ QUẢN LÝ SẢN PHẨM --------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.println("1. Physical Product");
                    System.out.println("2. Digital Product");
                    System.out.print("Chọn loại: ");
                    int type = Integer.parseInt(sc.nextLine());

                    Product p = ProductFactory.createProduct(type, sc);
                    if (p != null) {
                        db.addProduct(p);
                        System.out.println("Thêm sản phẩm thành công!");
                    }
                    break;

                case 2:
                    for (Product product : db.getProducts()) {
                        product.displayInfo();
                    }
                    break;

                case 3:
                    System.out.print("Nhập ID cần cập nhật: ");
                    String updateId = sc.nextLine();

                    Product product = db.findById(updateId);

                    if (product != null) {

                        System.out.print("New name: ");
                        product.setName(sc.nextLine());

                        System.out.print("New price: ");
                        product.setPrice(Double.parseDouble(sc.nextLine()));

                        System.out.println("Cập nhật thành công!");

                    } else {
                        System.out.println("Không tìm thấy sản phẩm!");
                    }
                    break;

                case 4:
                    System.out.print("Nhập ID cần xoá: ");
                    String deleteId = sc.nextLine();
                    db.deleteProduct(deleteId);
                    System.out.println("Đã xoá sản phẩm!");
                    break;

                case 5:
                    System.out.println("Thoát chương trình...");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}