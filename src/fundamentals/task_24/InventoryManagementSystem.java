
/*
 * TASK 01: PRODUCT INVENTORY MANAGEMENT SYSTEM
 *
 * Requirements:
 * 1. Create at least five Product objects.
 * 2. Store product IDs in ArrayList<Integer>.
 * 3. Store product objects in an array.
 * 4. Display all product details.
 * 5. Calculate total inventory value.
 * 6. Identify the highest-priced product.
 * 7. Search for a product using product ID.
 * 8. Display products that are out of stock.
 * 9. Demonstrate autoboxing and unboxing.
 */

package fundamentals.task_24;

import java.util.ArrayList;

public class InventoryManagementSystem {

    public static void main(String[] args) {

        Product[] products = new Product[5];

        products[0] = new Product(101, "Laptop", 65000, 10);
        products[1] = new Product(102, "Keyboard", 1500, 25);
        products[2] = new Product(103, "Mouse", 800, 0);
        products[3] = new Product(104, "Monitor", 12000, 8);
        products[4] = new Product(105, "Headphones", 2500, 0);

        // ArrayList stores wrapper objects.
        ArrayList<Integer> productIds = new ArrayList<>();

        // Autoboxing: int is automatically converted to Integer.
        for (Product product : products) {
            productIds.add(product.getProductId());
        }

        System.out.println("========== PRODUCT INVENTORY ==========");

        double totalInventoryValue = 0;

        for (Product product : products) {

            if (product == null) {
                continue;
            }

            product.displayProductDetails();

            totalInventoryValue += product.calculateInventoryValue();

            System.out.println("---------------------------------------");
        }

        System.out.println("\nTotal Inventory Value: " + totalInventoryValue);

        // Identify highest-priced product.
        Product highestPricedProduct = null;

        for (Product product : products) {

            if (product == null) {
                continue;
            }

            if (highestPricedProduct == null || product.getPrice() > highestPricedProduct.getPrice()) {

                highestPricedProduct = product;
            }
        }

        System.out.println("\n========== HIGHEST PRICED PRODUCT ==========");

        if (highestPricedProduct != null) {
            highestPricedProduct.displayProductDetails();
        }

        // Search product by ID.
        int searchId = 103;

        System.out.println("\n========== PRODUCT SEARCH ==========");

        Product searchedProduct = null;

        for (Product product : products) {

            if (product != null && product.getProductId() == searchId) {
                searchedProduct = product;
                break;
            }
        }

        if (searchedProduct != null) {
            System.out.println("Product Found:");
            searchedProduct.displayProductDetails();
        } else {
            System.out.println("Product not found.");
        }

        // Display out-of-stock products.
        System.out.println("\n========== OUT OF STOCK PRODUCTS ==========");

        boolean outOfStockFound = false;

        for (Product product : products) {

            if (product != null && !product.isAvailable()) {

                System.out.println(product.getProductId() + " - " + product.getProductName());

                outOfStockFound = true;
            }
        }

        if (!outOfStockFound) {
            System.out.println("No products are out of stock.");
        }

        // Unboxing: Integer is automatically converted to int.
        System.out.println("\n========== PRODUCT ID LIST ==========");

        for (Integer id : productIds) {

            int primitiveId = id;

            System.out.println("Product ID: " + primitiveId);
        }
    }
}