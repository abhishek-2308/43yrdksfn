import java.util.*;
import java.util.stream.*;
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString(){
        return id + " " + name + " " + price;
    }
}


 class main3 {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product(1, "Laptop", 50000),
            new Product(2, "Mouse", 500),
            new Product(3, "Keyboard", 1500),
            new Product(4, "Monitor", 8000)
        );

        // Filter products with price > 1000
        System.out.println("Products with price > 1000:");
        products.stream()
            .filter(p -> p.price > 1000)
            .forEach(System.out::println);

        // Sort products by price descending
        System.out.println("\nProducts sorted by price descending:");
        products.stream()
            .sorted((p1, p2) -> Double.compare(p2.price, p1.price))
            .forEach(System.out::println);

        // Map product names only
        System.out.println("\nProduct Names:");
        products.stream()
            .map(p -> p.name)
            .forEach(System.out::println);
    }
}
