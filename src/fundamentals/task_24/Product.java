package fundamentals.task_24;


/*
 * TASK 01: PRODUCT INVENTORY MANAGEMENT SYSTEM
 *
 * Scenario:
 * Develop a product inventory module for an e-commerce application.
 *
 * Requirements:
 * 1. Create a Product POJO.
 * 2. Keep all instance fields private.
 * 3. Provide no-argument and parameterized constructors.
 * 4. Implement getters and setters.
 * 5. Demonstrate autoboxing and unboxing.
 * 6. Calculate total inventory value for each product.
 * 7. Display product details.
 * 8. Validate price and stock quantity.
 *
 */

public class Product {

    private int productId;
    private String productName;
    private double price;
    private int stockQuantity;
    private boolean isAvailable;

    public Product() {
    }

    public Product(int productId, String productName, double price, int stockQuantity) {

        setProductId(productId);
        setProductName(productName);
        setPrice(price);
        setStockQuantity(stockQuantity);
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        if (productId > 0) {
            this.productId = productId;
        }
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName != null && !productName.isBlank()) {
            this.productName = productName;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (Double.isFinite(price) && price >= 0) {
            this.price = price;
        }
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity >= 0) {
            this.stockQuantity = stockQuantity;
            this.isAvailable = stockQuantity > 0;
        }
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public double calculateInventoryValue() {
        return price * stockQuantity;
    }

    public void displayProductDetails() {

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Available: " + isAvailable);
        System.out.println("Inventory Value: " + calculateInventoryValue());
    }
}