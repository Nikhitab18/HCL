import java.util.*;
import java.util.stream.Collectors;

class Order {
    int orderId;
    String customerName;
    String product;
    String category;
    double amount;
    String status;
    String city;

    Order(int orderId, String customerName, String product,
          String category, double amount, String status, String city) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.city = city;
    }

    public String toString() {
        return orderId + " " + customerName + " " + product + " "
                + category + " " + amount + " " + status + " " + city;
    }
}

public class OrderManagement {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(101, "Ravi", "Laptop", "Electronics", 60000, "Delivered", "Vijayawada"),
            new Order(102, "Priya", "Phone", "Electronics", 30000, "Pending", "Hyderabad"),
            new Order(103, "Arun", "Shoes", "Fashion", 5000, "Delivered", "Chennai"),
            new Order(104, "Sneha", "Watch", "Fashion", 8000, "Cancelled", "Vijayawada"),
            new Order(105, "Rahul", "Tablet", "Electronics", 25000, "Delivered", "Bangalore"),
            new Order(106, "Anu", "Bag", "Fashion", 4000, "Pending", "Hyderabad"),
            new Order(107, "Kiran", "TV", "Electronics", 45000, "Delivered", "Chennai"),
            new Order(108, "Meena", "Headphones", "Electronics", 7000, "Delivered", "Vijayawada"),
            new Order(109, "Vijay", "Jacket", "Fashion", 6000, "Delivered", "Bangalore"),
            new Order(110, "Neha", "Camera", "Electronics", 35000, "Pending", "Hyderabad")
        );

        System.out.println("Orders with amount > 20000 and Delivered:");
        orders.stream()
              .filter(o -> o.amount > 20000 && o.status.equals("Delivered"))
              .forEach(System.out::println);

        System.out.println("\nOrders sorted by amount:");
        orders.stream()
              .sorted(Comparator.comparingDouble(o -> o.amount))
              .forEach(System.out::println);

        Optional<Order> highest = orders.stream()
                .max(Comparator.comparingDouble(o -> o.amount));

        Optional<Order> lowest = orders.stream()
                .min(Comparator.comparingDouble(o -> o.amount));

        System.out.println("\nHighest Order:");
        System.out.println(highest.get());

        System.out.println("\nLowest Order:");
        System.out.println(lowest.get());

        double totalSales = orders.stream()
                .mapToDouble(o -> o.amount)
                .sum();

        System.out.println("\nTotal Sales: " + totalSales);

        long count = orders.stream().count();

        System.out.println("Number of Orders: " + count);

        Map<String, Long> categoryGroup = orders.stream()
                .collect(Collectors.groupingBy(o -> o.category, Collectors.counting()));

        System.out.println("\nOrders by Category:");
        System.out.println(categoryGroup);

        Map<String, Long> cityGroup = orders.stream()
                .collect(Collectors.groupingBy(o -> o.city, Collectors.counting()));

        System.out.println("\nOrders by City:");
        System.out.println(cityGroup);

        double average = orders.stream()
                .mapToDouble(o -> o.amount)
                .average()
                .orElse(0);

        System.out.println("\nAverage Order Amount: " + average);
    }
}