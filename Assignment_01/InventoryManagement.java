import java.util.*;
import java.io.*;

public class InventoryManagement {
    static ArrayList<Product> products = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "inventory.txt";

    public static void main(String args[]) {
        loadProducts();

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateProduct();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    System.out.println("Exiting the Program...");
                    break;
                case 7:
                    System.out.println("Invalid Choice.");
                    break;

            }
        } while (choice != 6);
    }

    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        products.add(new Product(id, name, quantity, price, category));
        saveProducts();

        System.out.println("Product added successfully!");
    }

    static void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product p : products) {
            p.display();
        }
    }

    static void searchProduct() {
        System.out.print("Enter Product ID to search: ");
        int id = sc.nextInt();

        for (Product p : products) {
            if (p.productId == id) {
                System.out.println("Product found:");
                p.display();
                return;
            }
        }
        System.out.println("Product not found.");
    }

    static void updateProduct() {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Product p : products) {
            if (p.productId == id) {
                System.out.print("Enter New Product Name: ");
                p.productName = sc.nextLine();

                System.out.print("Enter New Quantity: ");
                p.quantity = sc.nextInt();

                System.out.print("Enter New Price: ");
                p.price = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter New Category: ");
                p.category = sc.nextLine();

                saveProducts();
                System.out.println("Product updated successfully!");
                return;
            }
        }

        System.out.println("Product not found.");
    }

    static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();

        for (Product p : products) {
            if (p.productId == id) {
                products.remove(p);
                saveProducts();
                System.out.println("Product deleted successfully!");
                return;
            }
        }

        System.out.println("Product not found.");
    }

    static void saveProducts() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Product p : products) {
                writer.write(p.toFileString());
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving products.");
        }
    }

    static void loadProducts() {
        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int quantity = Integer.parseInt(data[2]);
                double price = Double.parseDouble(data[3]);
                String category = data[4];

                products.add(new Product(id, name, quantity, price, category));
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error loading products.");
        }
    }

}
