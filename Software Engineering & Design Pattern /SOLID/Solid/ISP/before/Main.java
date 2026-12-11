package ISP.before;

// One interface is trying to handle two different responsibilities
interface Worker {
    void work();
    void eat();
}

class RobotWorker implements Worker {

    public void work() {
        System.out.println("Robot working...");
    }

    public void eat() {

        // Robots don't eat, but the interface forces us to implement this.
        throw new UnsupportedOperationException("Robots don't eat!");
    }
}

public class Main {

    public static void main(String[] args) {

        RobotWorker robot = new RobotWorker();

        robot.work();

        // Calling this will cause an exception.
        robot.eat();
    }
}