package Day_14.com.eshop.tester;

import java.util.HashSet;
import com.eshop.core.Product;

public class TestProducts {
    public static void main(String[] args) {
        // Create sample products
        Product product1 = new Product(101, "Bread", "Food", 100, 50);
        Product product2 = new Product(10, "Biscuits", "Food", 100, 50);
        Product product3 = new Product(50, "Bread", "Food", 100, 50);
        Product product4 = new Product(49, "Bread", "Food", 100, 50);
        Product product5 = new Product(10, "Rice", "Grains", 100, 50);
        
        // Create a HashSet to store products
        HashSet<Product> products = new HashSet<>();
        
        // Add products to the HashSet
        System.out.println("Adding product1 (id=101): " + products.add(product1));
        System.out.println("Adding product2 (id=10): " + products.add(product2));
        System.out.println("Adding product3 (id=50): " + products.add(product3));
        System.out.println("Adding product4 (id=49): " + products.add(product4));
        System.out.println("Adding product5 (id=10, duplicate of product2): " + products.add(product5));
        
        // Display all products in the set
        System.out.println("\nProducts in the set (" + products.size() + "):");
        for (Product p : products) {
            System.out.println(p);
        }
        
        // Test the equals and hashCode methods
        System.out.println("\nTesting equality:");
        System.out.println("product2.equals(product5): " + product2.equals(product5));
        System.out.println("product2.hashCode() == product5.hashCode(): " + 
                          (product2.hashCode() == product5.hashCode()));
    }
}
