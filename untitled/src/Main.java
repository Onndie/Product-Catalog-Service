import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Catalog catalog = new Catalog();
    private static final Authorization Authorization = new Authorization();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Login\n2. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                login();
                if (Authorization.isLoggedIn()) {
                    manageCatalog();
                }
            } else {
                break;
            }
        }
    }


    private static void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        Authorization.login(username, password);
    }

    private static void manageCatalog() {
        while (true) {
            System.out.println("\n1. Add Product\n2. Update Product\n3. Delete Product\n4. View Products\n5. Search Products\n6. Logout");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    updateProduct();
                    break;
                case 3:
                    deleteProduct();
                    break;
                case 4:
                    catalog.viewProducts();
                    break;
                case 5:
                    searchProducts();
                    break;
                case 6:
                    Authorization.logout();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void addProduct() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Brand: ");
        String brand = scanner.nextLine();
        System.out.print("Price: ");
        double price = scanner.nextDouble();
        System.out.print("stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine(); // consume newline
        catalog.addProduct(name, category, brand, price, stock);
    }

    private static void updateProduct() {
        System.out.print("Product ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("New Name: ");
        String name = scanner.nextLine();
        System.out.print("New Category: ");
        String category = scanner.nextLine();
        System.out.print("New Brand: ");
        String brand = scanner.nextLine();
        System.out.print("New Price: ");
        double price = scanner.nextDouble();
        System.out.print("stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine(); // consume newline
        catalog.updateProduct(id, name, category, brand, price, stock);
    }

    private static void deleteProduct() {
        System.out.print("Product ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        catalog.deleteProduct(id);
    }

    private static void searchProducts() {
        System.out.print("Category (leave empty for all): ");
        String category = scanner.nextLine();
        System.out.print("Brand (leave empty for all): ");
        String brand = scanner.nextLine();
        catalog.searchProducts(category, brand);
    }



}