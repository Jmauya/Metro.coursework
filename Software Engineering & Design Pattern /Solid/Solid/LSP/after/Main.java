package LSP.after;

abstract class Bird {

    public abstract void eat();
}

// Only birds that can actually fly will implement this interface
interface Flyable {
    void fly();
}

class Sparrow extends Bird implements Flyable {

    public void eat() {
        System.out.println("Sparrow eating seeds.");
    }

    public void fly() {
        System.out.println("Sparrow flying.");
    }
}

class Penguin extends Bird {

    public void eat() {
        System.out.println("Penguin eating fish.");
    }

    // Penguins cannot fly, but they can swim.
    public void swim() {
        System.out.println("Penguin swimming.");
    }
}

public class Main {

    public static void main(String[] args) {

        Sparrow sparrow = new Sparrow();
        Penguin penguin = new Penguin();

        sparrow.eat();
        sparrow.fly();

        penguin.eat();
        penguin.swim();

        // Only objects that implement Flyable can be assigned here.
        Flyable flyingBird = sparrow;
        flyingBird.fly();

        // This won't work because Penguin does not implement Flyable.
        // Flyable flyingBird2 = penguin;
    }
}