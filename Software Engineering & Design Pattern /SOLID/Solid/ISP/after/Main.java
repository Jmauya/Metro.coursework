package ISP.after;

// Separate interfaces for separate capabilities
interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

class RobotWorker implements Workable {

    public void work() {
        System.out.println("Robot working...");
    }

    // No need to implement eat() because robots don't eat.
}

class HumanWorker implements Workable, Eatable {

    public void work() {
        System.out.println("Human working...");
    }

    public void eat() {
        System.out.println("Human on lunch break.");
    }
}

public class Main {

    public static void main(String[] args) {

        RobotWorker robot = new RobotWorker();
        HumanWorker human = new HumanWorker();

        robot.work();

        human.work();
        human.eat();
    }
}