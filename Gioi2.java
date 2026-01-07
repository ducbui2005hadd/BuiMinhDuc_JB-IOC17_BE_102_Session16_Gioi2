import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Gioi2 {

    static class Product {
        private String name;
        private double price;

        public Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return "Product{name='" + name + "', price=" + price + "}";
        }
    }

    interface ProductProcessor {
        double calculateTotalValue(List<Product> products);

        static void printProductList(List<Product> products) {
            System.out.println("Danh sách sản phẩm:");
            for (Product p : products) {
                System.out.println(p);
            }
        }

        default boolean hasExpensiveProduct(List<Product> products) {
            Predicate<Product> isExpensive = p -> p.getPrice() > 100;
            return products.stream().anyMatch(isExpensive);
        }
    }

    static class ProductProcessorImpl implements ProductProcessor {
        @Override
        public double calculateTotalValue(List<Product> products) {
            return products.stream().mapToDouble(Product::getPrice).sum();
        }
    }

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1500.0));
        products.add(new Product("Mouse", 25.5));
        products.add(new Product("Keyboard", 150.0));
        products.add(new Product("USB", 15.0));

        ProductProcessor processor = new ProductProcessorImpl();

        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Danh sách có chứa sản phẩm đắt tiền (> 100)");
        } else {
            System.out.println("Không có sản phẩm đắt tiền");
        }

        double totalValue = processor.calculateTotalValue(products);
        System.out.println("Tổng giá trị các sản phẩm: " + totalValue);

        ProductProcessor.printProductList(products);
    }
}