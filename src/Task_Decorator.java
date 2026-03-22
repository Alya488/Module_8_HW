import java.util.Scanner;

interface Beverage {
    String getDescription();
    double cost();
}

class Espresso implements Beverage {
    public String getDescription() { return "espresso"; }
    public double cost() { return 2.0; }
}

class Tea implements Beverage {
    public String getDescription() { return "tea"; }
    public double cost() { return 1.5; }
}

class Latte implements Beverage {
    public String getDescription() { return "latte"; }
    public double cost() { return 2.5; }
}

class Mocha implements Beverage {
    public String getDescription() { return "mocha"; }
    public double cost() { return 3.0; }
}

abstract class BeverageDecorator implements Beverage {
    protected Beverage b;
    public BeverageDecorator(Beverage b) { this.b = b; }
    public String getDescription() { return b.getDescription(); }
    public double cost() { return b.cost(); }
}

class Milk extends BeverageDecorator {
    public Milk(Beverage b) { super(b); }
    public String getDescription() { return b.getDescription() + " milk"; }
    public double cost() { return b.cost() + 0.5; }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage b) { super(b); }
    public String getDescription() { return b.getDescription() + " sugar"; }
    public double cost() { return b.cost() + 0.2; }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage b) { super(b); }
    public String getDescription() { return b.getDescription() + " cream"; }
    public double cost() { return b.cost() + 0.7; }
}

class Syrup extends BeverageDecorator {
    public Syrup(Beverage b) { super(b); }
    public String getDescription() { return b.getDescription() + " syrup"; }
    public double cost() { return b.cost() + 0.4; }
}

class Chocolate extends BeverageDecorator {
    public Chocolate(Beverage b) { super(b); }
    public String getDescription() { return b.getDescription() + " chocolate"; }
    public double cost() { return b.cost() + 0.6; }
}

public class Task_Decorator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Beverage bev = new Espresso(); // base

        if (sc.hasNext() && sc.next().equals("1")) bev = new Milk(bev);
        if (sc.hasNext() && sc.next().equals("1")) bev = new Sugar(bev);
        if (sc.hasNext() && sc.next().equals("1")) bev = new WhippedCream(bev);
        if (sc.hasNext() && sc.next().equals("1")) bev = new Syrup(bev);
        if (sc.hasNext() && sc.next().equals("1")) bev = new Chocolate(bev);

        System.out.println("order: " + bev.getDescription());
        System.out.println("total: " + bev.cost());
    }
}

