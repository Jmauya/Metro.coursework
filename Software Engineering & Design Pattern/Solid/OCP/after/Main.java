package OCP.after;

// All discount types will follow this same interface
interface DiscountStrategy {
    double apply(double price);
}

class RegularDiscount implements DiscountStrategy {

    public double apply(double price) {
        return price;
    }
}

class SilverDiscount implements DiscountStrategy {

    public double apply(double price) {
        return price * 0.95;
    }
}

class GoldDiscount implements DiscountStrategy {

    public double apply(double price) {
        return price * 0.90;
    }
}

class DiscountCalculator {

    public double getDiscount(DiscountStrategy strategy, double price) {
        // We don't need to know which discount type is being used.
        // The selected class will handle the calculation.
        return strategy.apply(price);
    }
}

public class Main {

    public static void main(String[] args) {

        DiscountCalculator calculator = new DiscountCalculator();

        System.out.println(calculator.getDiscount(new RegularDiscount(), 1000));
        System.out.println(calculator.getDiscount(new SilverDiscount(), 1000));
        System.out.println(calculator.getDiscount(new GoldDiscount(), 1000));

        // Need a Platinum discount later?
        // Just create a new class implementing DiscountStrategy.
        // No need to change DiscountCalculator.
    }
}