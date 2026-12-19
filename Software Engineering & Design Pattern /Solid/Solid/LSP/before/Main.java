package LSP.before;

class Bird {

    public void fly() {
        System.out.println("Flying high!");
    }
}

class Penguin extends Bird {

    @Override
    public void fly() {

        // A penguin cannot fly, so this method throws an exception.
        throw new UnsupportedOperationException("Penguins can't fly!");
    }
}

public class Main {

    public static void main(String[] args) {

            Bird sparrow = new Bird();
            Bird penguin = new Penguin();

        sparrow.fly();
        // This will cause an exception even though Penguin is a Bird.
        penguin.fly();
    }
}