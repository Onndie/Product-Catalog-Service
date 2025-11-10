import java.util.HashMap;
import java.util.Map;

public class Catalog {
    private Map<Integer, Product> products = new HashMap<>();
    private int nextId = 1;


    public void addProduct(String name, String category, String brand, double price, int stock) {
        Product product = new Product(nextId++, name, category, brand, price, stock);
        products.put(product.getId(), product);
        System.out.println(product);
    }

    public void deleteProduct(int id) {
        if (products.remove(id) != null) {
            System.out.println("Product with id " + id + " deleted");
        } else {
            System.out.println("Product not found");
        }
    }


    public void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products");
        } else {
            products.values().forEach(System.out::println);
        }
    }

    public void searchProducts(String category, String brand) {
        products.values().stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category) || p.getBrand().equalsIgnoreCase(brand))
                .forEach(System.out::println);
    }

    public void updateProduct(int id, String name, String category, String brand, double price, int stock) {
        Product product = products.get(id);
        if (product != null) {
            products.put(id, new Product(id, name, category, brand, price, stock));
            System.out.println("Product updated: " + products.get(id));
        } else {
            System.out.println("Product not found!");
        }
    }

}


