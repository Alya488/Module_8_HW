import java.util.Scanner;

interface IPaymentProcessor {
    void processPayment(double amount);
}

class PayPalPaymentProcessor implements IPaymentProcessor {
    public void processPayment(double amount) { System.out.println("paypal pay " + amount); }
}

class StripePaymentService {
    public void makeTransaction(double total) { System.out.println("stripe trans " + total); }
}

class SquarePaymentService {
    public void executeOrder(double val) { System.out.println("square exec " + val); }
}

class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripe = new StripePaymentService();
    public void processPayment(double amount) { stripe.makeTransaction(amount); }
}

class SquarePaymentAdapter implements IPaymentProcessor {
    private SquarePaymentService square = new SquarePaymentService();
    public void processPayment(double amount) { square.executeOrder(amount); }
}

public class Task_Adapter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IPaymentProcessor p;

        String choice = sc.hasNext() ? sc.next() : "1";

        if (choice.equals("2")) p = new StripePaymentAdapter();
        else if (choice.equals("3")) p = new SquarePaymentAdapter();
        else p = new PayPalPaymentProcessor();

        p.processPayment(100.0);
    }
}

