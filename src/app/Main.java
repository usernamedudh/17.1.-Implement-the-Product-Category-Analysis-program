package app;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200.0),
                new Product("Coffee Maker", "Appliances", 80.0),
                new Product("Headphones", "Electronics", 150.0),
                new Product("Blender", "Appliances", 50.0),
                new Product("Smartphone", "Electronics", 900.0),
                new Product("Microwave", "Appliances", 200.0),
                new Product("Chair", "Furniture", 120.0),
                new Product("Table", "Furniture", 300.0)
        );

        Map<String, Double> avgPriceByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.averagingDouble(Product::getPrice)
                ));

        System.out.println("Середня ціна по категоріях:");
        avgPriceByCategory.forEach((category, avg) ->
                System.out.println(category + " -> " + avg));

        Optional<Map.Entry<String, Double>> maxCategory = avgPriceByCategory.entrySet().stream()
                .max(Map.Entry.comparingByValue());

        maxCategory.ifPresent(entry ->
                System.out.println("\nКатегорія з найвищою середньою ціною: " +
                        entry.getKey() + " (" + entry.getValue() + ")"));
    }
}
