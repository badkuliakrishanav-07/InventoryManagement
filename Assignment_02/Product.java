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

    public String toString() {
        return productId + "   " + productName + "   " + quantity + "   " + price + "   " + category;
    }
}