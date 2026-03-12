package ss05btth;

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ProductManager manager = new ProductManager();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị sản phẩm");
            System.out.println("3. Cập nhật số lượng");
            System.out.println("4. Xóa sản phẩm hết hàng");
            System.out.println("5. Thoát");

            System.out.print("Chọn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    manager.displayProducts();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    manager.deleteOutOfStock();
                    System.out.println("Đã xóa sản phẩm hết hàng.");
                    break;

                case 5:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Chọn sai!");
            }

        } while (choice != 5);

    }

    static void addProduct() {

        try {

            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Price: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Quantity: ");
            int qty = Integer.parseInt(sc.nextLine());

            System.out.print("Category: ");
            String category = sc.nextLine();

            Product p = new Product(id, name, price, qty, category);

            manager.addProduct(p);

            System.out.println("Thêm thành công!");

        } catch (InvalidProductException e) {

            System.out.println(e.getMessage());

        }

    }

    static void updateProduct() {

        try {

            System.out.print("Nhập ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập số lượng mới: ");
            int qty = Integer.parseInt(sc.nextLine());

            manager.updateQuantity(id, qty);

            System.out.println("Cập nhật thành công!");

        } catch (InvalidProductException e) {

            System.out.println(e.getMessage());

        }

    }

}