public class Main {
    public static void main(String[] args) {
      
        Pizza pizza1 = new StuffedCrustDecorator(
                new MushroomTopping(
                        new CheeseTopping(
                                new PlainPizza())));


    
        Pizza pizza2 = new MushroomTopping(
                new CheeseTopping(
                        new StuffedCrustDecorator(
                                new PlainPizza())));

        System.out.println("Pizza 1: " + pizza1.getDescription() + " | Cost: " + pizza1.getCost());
        System.out.println("Pizza 2: " + pizza2.getDescription() + " | Cost: " + pizza2.getCost());

     
        System.out.println("Why totals differ: StuffedCrust applies a 15% multiplier to the running cost, so wrapping it last scales the flat toppings too.");
    }
}
