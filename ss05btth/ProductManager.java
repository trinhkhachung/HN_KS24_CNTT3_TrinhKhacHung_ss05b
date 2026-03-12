package ss05btth;

import java.util.*;
import java.util.stream.*;

public class ProductManager {

    List<Product> products = new ArrayList<>();

    public void addProduct(Product p) throws InvalidProductException {

        boolean exist = products.stream()
                .anyMatch(product -> product.getId() == p.getId());

        if (exist) {
            throw new InvalidProductException("ID đã tồn tại!");
        }

        products.add(p);
    }

    public void displayProducts() {

        System.out.println("ID\tName\tPrice\tQty\tCategory");

        products.forEach(p -> System.out.println(
                p.getId() + "\t" +
                        p.getName() + "\t" +
                        p.getPrice() + "\t" +
                        p.getQuantity() + "\t" +
                        p.getCategory()));
    }

    public void updateQuantity(int id, int quantity) throws InvalidProductException {

        Optional<Product> product = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (product.isPresent()) {
            product.get().setQuantity(quantity);
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }
    }

    public void deleteOutOfStock() {

        products.removeIf(p -> p.getQuantity() == 0);

    }

}