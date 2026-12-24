import java.util.ArrayList;
import java.util.List;

public class Productservice {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void displayProducts() {
        for (Product product : products) {
            System.out.println(product);
            System.out.printf("Final price: %.2f%n", product.calculatePrice());
        }
    }

    public double calculateTotal() {
        double total = 0;

        for (Product product : products) {
            total += product.calculatePrice();
        }

        return total;
    }
}
