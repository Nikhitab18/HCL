import java.util.function.*;

public class ShoppingApp {

    interface Welcome {
        void display();
    }

    interface GST {
        double calculate(double price);
    }

    interface Bill {
        double calculate(double price, int quantity);
    }

    interface Discount {
        double calculate(double amount);
    }

    interface Payable {
        double calculate(double amount);
    }

    public static void main(String[] args) {

        double price = 1000.0;
        int quantity = 2;

        Welcome w = () ->
            System.out.println("Welcome to Shopping Application");

        GST g = p -> p * 0.18;

        Bill b = (p, q) -> p * q;

        Discount d = p -> p * 0.10;

        Payable f = p -> {
            double discount = p * 0.10;
            double amount = p - discount;
            return amount;
        };

        w.display();

        double gst = g.calculate(price);
        double total = b.calculate(price, quantity);
        double discount = d.calculate(total);
        double finalAmount = f.calculate(total);

        System.out.println("Product Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("18% GST: " + gst);
        System.out.println("Total Bill: " + total);
        System.out.println("10% Discount: " + discount);
        System.out.println("Final Payable Amount: " + finalAmount);
    }
}