import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

public class InventoryGUI extends JFrame implements ActionListener {

    ArrayList<Product> products = new ArrayList<>();
    JTextField idField, nameField, quantityField, priceField, categoryField;
    JTextArea displayArea;
    JButton addButton, updateButton, deleteButton, searchButton, clearButton;
    final String FILE_NAME = "inventory.txt";

    InventoryGUI() {
        setTitle("Inventory Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2));

        inputPanel.add(new JLabel("Product ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Product Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        inputPanel.add(quantityField);

        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        inputPanel.add(categoryField);

        add(inputPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        searchButton = new JButton("Search");
        clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.CENTER);

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.SOUTH);

        addButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        searchButton.addActionListener(this);
        clearButton.addActionListener(this);

        loadProducts();
        displayProducts();

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            addProduct();
        } else if (e.getSource() == updateButton) {
            updateProduct();
        } else if (e.getSource() == deleteButton) {
            deleteProduct();
        } else if (e.getSource() == searchButton) {
            searchProduct();
        } else if (e.getSource() == clearButton) {
            clearFields();
        }
    }

    void addProduct() {
        try {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            int quantity = Integer.parseInt(quantityField.getText());
            double price = Double.parseDouble(priceField.getText());
            String category = categoryField.getText();

            products.add(new Product(id, name, quantity, price, category));
            saveProducts();
            displayProducts();
            clearFields();

            JOptionPane.showMessageDialog(this, "Product Added Successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter valid data!");
        }
    }

    void updateProduct() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (Product p : products) {
                if (p.productId == id) {
                    p.productName = nameField.getText();
                    p.quantity = Integer.parseInt(quantityField.getText());
                    p.price = Double.parseDouble(priceField.getText());
                    p.category = categoryField.getText();

                    saveProducts();
                    displayProducts();
                    clearFields();

                    JOptionPane.showMessageDialog(this, "Product Updated!");
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Product Not Found!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter valid data!");
        }
    }

    void deleteProduct() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (Product p : products) {
                if (p.productId == id) {
                    products.remove(p);
                    saveProducts();
                    displayProducts();
                    clearFields();

                    JOptionPane.showMessageDialog(this, "Product Deleted!");
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Product Not Found!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter valid ID!");
        }
    }

    void searchProduct() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (Product p : products) {
                if (p.productId == id) {
                    nameField.setText(p.productName);
                    quantityField.setText(String.valueOf(p.quantity));
                    priceField.setText(String.valueOf(p.price));
                    categoryField.setText(p.category);

                    JOptionPane.showMessageDialog(this, "Product Found!");
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, "Product Not Found!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter valid ID!");
        }
    }

    void displayProducts() {
        displayArea.setText("ID   Name   Quantity   Price   Category\n");
        displayArea.append("-----------------------------------------\n");

        for (Product p : products) {
            displayArea.append(p.toString() + "\n");
        }
    }

    void clearFields() {
        idField.setText("");
        nameField.setText("");
        quantityField.setText("");
        priceField.setText("");
        categoryField.setText("");
    }

    void saveProducts() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

            for (Product p : products) {
                writer.write(p.toFileString());
                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error Saving File!");
        }
    }

    void loadProducts() {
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
            JOptionPane.showMessageDialog(this, "Error Loading File!");
        }
    }

    public static void main(String[] args) {
        new InventoryGUI();
    }
}
