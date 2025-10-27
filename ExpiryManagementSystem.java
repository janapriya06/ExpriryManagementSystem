import java.text.SimpleDateFormat;
import java.util.*;

class Product {
    private int id;
    private String name;
    private Date manufactureDate;
    private Date expiryDate;

    public Product(int id, String name, Date manufactureDate, Date expiryDate) {
        this.id = id;
        this.name = name;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        return "ID: " + id + ", Name: " + name +
                ", Mfg: " + sdf.format(manufactureDate) +
                ", Expiry: " + sdf.format(expiryDate);
    }
}

public class ExpiryManagementSystem {
    private static List<Product> productList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);
    private static SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Expiry Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Check Expired Products");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> displayProducts();
                case 3 -> checkExpiredProducts();
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    private static void addProduct() {
        try {
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Manufacturing Date (dd-MM-yyyy): ");
            Date mfg = sdf.parse(sc.nextLine());
            System.out.print("Enter Expiry Date (dd-MM-yyyy): ");
            Date expiry = sdf.parse(sc.nextLine());

            Product product = new Product(id, name, mfg, expiry);
            productList.add(product);
            System.out.println("Product added successfully!");
        } catch (Exception e) {
            System.out.println("Invalid input. Try again.");
        }
    }

    private static void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        System.out.println("\n--- Product List ---");
        for (Product p : productList) {
            System.out.println(p);
        }
    }

    private static void checkExpiredProducts() {
        Date today = new Date();
        boolean found = false;
        System.out.println("\n--- Expired Products ---");
        for (Product p : productList) {
            if (p.getExpiryDate().before(today)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("No expired products.");
    }
}
