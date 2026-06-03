import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductManagement {
    static Map<Integer, Product> products = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine().trim());

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> editProduct();
                case 3 -> deleteProduct();
                case 4 -> displayProducts();
                case 5 -> filterProducts();
                case 6 -> totalValue();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Product Price: ");
        double price = Double.parseDouble(sc.nextLine().trim());
        products.put(id, new Product(id, name, price));
        System.out.println("Product added successfully.");
    }

    static void editProduct() {
        System.out.print("Enter Product ID to edit: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        Product p = products.get(id);
        if (p == null) { System.out.println("Product not found."); return; }
        System.out.print("Enter new Product Name: ");
        p.setName(sc.nextLine().trim());
        System.out.print("Enter new Product Price: ");
        p.setPrice(Double.parseDouble(sc.nextLine().trim()));
        System.out.println("Product updated successfully.");
    }

    static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        if (products.remove(id) != null) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    static void displayProducts() {
        products.values().forEach(System.out::println);
    }

    static void filterProducts() {
        System.out.println("Products with price greater than 100:");
        products.values().stream()
                .filter(p -> p.getPrice() > 100)
                .forEach(System.out::println);
    }

    static void totalValue() {
        double total = products.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("Total value of products: " + total);
    }
}