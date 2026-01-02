package exercise;

/**
 * ISP Exercise - This code violates the Interface Segregation Principle
 * 
 * Problem: The Worker interface is too "fat" - it forces all implementers
 * to have methods they don't need. A Robot doesn't eat(), and a 
 * Human worker might not need all methods.
 * 
 * ISP states: "Clients should not be forced to depend on interfaces 
 * they do not use."
 * 
 * Your task: Refactor this code to follow the Interface Segregation Principle
 */

// Fat interface - violates ISP
interface Worker {
    void work();
    void eat();
    void sleep();
    void attendMeeting();
    void writeReport();
}

// Human worker can do all of these
class HumanWorker implements Worker {
    @Override
    public void work() {
        System.out.println("Human working on tasks");
    }

    @Override
    public void eat() {
        System.out.println("Human eating lunch");
    }

    @Override
    public void sleep() {
        System.out.println("Human sleeping");
    }

    @Override
    public void attendMeeting() {
        System.out.println("Human attending meeting");
    }

    @Override
    public void writeReport() {
        System.out.println("Human writing report");
    }
}

// Robot worker - forced to implement methods it doesn't need!
class RobotWorker implements Worker {
    @Override
    public void work() {
        System.out.println("Robot working efficiently");
    }

    // Robot doesn't eat! But forced to implement this.
    @Override
    public void eat() {
        // Do nothing - VIOLATES ISP!
        throw new UnsupportedOperationException("Robots don't eat!");
    }

    // Robot doesn't sleep! But forced to implement this.
    @Override
    public void sleep() {
        // Do nothing - VIOLATES ISP!
        throw new UnsupportedOperationException("Robots don't sleep!");
    }

    @Override
    public void attendMeeting() {
        System.out.println("Robot attending meeting via video");
    }

    @Override
    public void writeReport() {
        System.out.println("Robot generating automated report");
    }
}

// Intern - doesn't write reports but forced to implement it!
class InternWorker implements Worker {
    @Override
    public void work() {
        System.out.println("Intern learning and working");
    }

    @Override
    public void eat() {
        System.out.println("Intern eating lunch");
    }

    @Override
    public void sleep() {
        System.out.println("Intern sleeping");
    }

    @Override
    public void attendMeeting() {
        System.out.println("Intern observing meeting");
    }

    // Interns typically don't write official reports!
    @Override
    public void writeReport() {
        // Do nothing - VIOLATES ISP!
        throw new UnsupportedOperationException("Interns don't write official reports!");
    }
}

public class Main {
    public static void main(String[] args) {
        Worker human = new HumanWorker();
        Worker robot = new RobotWorker();
        Worker intern = new InternWorker();

        System.out.println("=== Human Worker ===");
        human.work();
        human.eat();

        System.out.println("\n=== Robot Worker ===");
        robot.work();
        try {
            robot.eat();  // This will throw an exception!
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== Intern Worker ===");
        intern.work();
        try {
            intern.writeReport();  // This will throw an exception!
        } catch (UnsupportedOperationException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
