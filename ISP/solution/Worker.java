package solution;

/**
 * ISP Solution - Refactored to follow the Interface Segregation Principle
 * 
 * The fat Worker interface has been split into smaller, focused interfaces:
 * - Workable: For entities that can work
 * - Eatable: For entities that need to eat
 * - Sleepable: For entities that need sleep
 * - MeetingAttendee: For entities that attend meetings
 * - ReportWriter: For entities that write reports
 * 
 * Each class now only implements the interfaces it actually needs!
 */

// Segregated interfaces - each has a single responsibility
interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

interface Sleepable {
    void sleep();
}

interface MeetingAttendee {
    void attendMeeting();
}

interface ReportWriter {
    void writeReport();
}

// Human worker implements all relevant interfaces
class HumanWorker implements Workable, Eatable, Sleepable, MeetingAttendee, ReportWriter {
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

// Robot worker only implements what it can actually do
class RobotWorker implements Workable, MeetingAttendee, ReportWriter {
    @Override
    public void work() {
        System.out.println("Robot working efficiently");
    }

    @Override
    public void attendMeeting() {
        System.out.println("Robot attending meeting via video");
    }

    @Override
    public void writeReport() {
        System.out.println("Robot generating automated report");
    }
    
    // No eat() or sleep() methods - Robot doesn't need them!
}

// Intern only implements what they actually do
class InternWorker implements Workable, Eatable, Sleepable, MeetingAttendee {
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
    
    // No writeReport() - Interns don't write official reports!
}

// Manager class showing how to use segregated interfaces
class WorkScheduler {
    public void scheduleWork(Workable worker) {
        System.out.println("Scheduling work...");
        worker.work();
    }

    public void scheduleLunch(Eatable eater) {
        System.out.println("Scheduling lunch break...");
        eater.eat();
    }

    public void scheduleMeeting(MeetingAttendee attendee) {
        System.out.println("Scheduling meeting...");
        attendee.attendMeeting();
    }
}

public class Main {
    public static void main(String[] args) {
        HumanWorker human = new HumanWorker();
        RobotWorker robot = new RobotWorker();
        InternWorker intern = new InternWorker();
        
        WorkScheduler scheduler = new WorkScheduler();

        System.out.println("=== Human Worker ===");
        scheduler.scheduleWork(human);
        scheduler.scheduleLunch(human);
        scheduler.scheduleMeeting(human);

        System.out.println("\n=== Robot Worker ===");
        scheduler.scheduleWork(robot);
        // scheduler.scheduleLunch(robot);  // Won't compile - Robot doesn't implement Eatable!
        scheduler.scheduleMeeting(robot);

        System.out.println("\n=== Intern Worker ===");
        scheduler.scheduleWork(intern);
        scheduler.scheduleLunch(intern);
        scheduler.scheduleMeeting(intern);
        
        // Type-safe: Only entities that can write reports
        System.out.println("\n=== Report Generation ===");
        ReportWriter[] writers = {human, robot};  // Intern can't be added here!
        for (ReportWriter writer : writers) {
            writer.writeReport();
        }
    }
}
