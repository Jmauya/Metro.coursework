package OCP.before;

class DiscountCalculator {

    public double getDiscount(String customerType, double price) {

        if (customerType.equals("REGULAR")) {
            return price;

        } else if (customerType.equals("SILVER")) {
            return price * 0.95;

        } else if (customerType.equals("GOLD")) {
            return price * 0.90;
        }

        // What if we introduce a new customer type tomorrow?
        // We will have to come back and modify this method again.
        return price;
    }
}

public class Main {

    public static void main(String[] args) {

        DiscountCalculator calculator = new DiscountCalculator();

        System.out.println(calculator.getDiscount("REGULAR", 1000));
        System.out.println(calculator.getDiscount("SILVER", 1000));
        System.out.println(calculator.getDiscount("GOLD", 1000));
    }
}