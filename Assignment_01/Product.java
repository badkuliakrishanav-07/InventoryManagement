class Product {
    int productId;
    String productName;
    int quantity;
    double price;
    String category;

    Product(int productId, String productName, int quantity, double price, String category) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.category = category;
    }

    public String toFileString() {
        return productId + "," + productName + "," + quantity + "," + price + "," + category;
    }

    public void display() {
        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Category: " + category);
        System.out.println("----------------------------");
    }

}