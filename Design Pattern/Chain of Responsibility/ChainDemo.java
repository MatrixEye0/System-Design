
/*
 CHAIN OF RESPONSIBILITY DESIGN PATTERN
 Category: Behavioral Design Pattern

 Example: Leave Approval System
*/


// STEP 1: HANDLER
// Common abstract class.
// Har handler ke paas next handler ka reference hoga.

abstract class LeaveHandler {

    protected LeaveHandler nextHandler;

    // Next handler set karne ke liye.
    public void setNext(LeaveHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // Har handler request ko check karega.
    public abstract void handleRequest(int days);
}


// STEP 2: CONCRETE HANDLER - MANAGER

class Manager extends LeaveHandler {

    @Override
    public void handleRequest(int days) {

        if (days <= 2) {

            System.out.println(
                "Manager approved " + days + " days leave."
            );

        } else {

            System.out.println(
                "Manager cannot approve. Forwarding to Senior Manager..."
            );

            // Next handler ko request forward.
            if (nextHandler != null) {
                nextHandler.handleRequest(days);
            }
        }
    }
}


// STEP 3: CONCRETE HANDLER - SENIOR MANAGER

class SeniorManager extends LeaveHandler {

    @Override
    public void handleRequest(int days) {

        if (days <= 5) {

            System.out.println(
                "Senior Manager approved " + days + " days leave."
            );

        } else {

            System.out.println(
                "Senior Manager cannot approve. Forwarding to Director..."
            );

            if (nextHandler != null) {
                nextHandler.handleRequest(days);
            }
        }
    }
}


// STEP 4: CONCRETE HANDLER - DIRECTOR

class Director extends LeaveHandler {

    @Override
    public void handleRequest(int days) {

        if (days <= 10) {

            System.out.println(
                "Director approved " + days + " days leave."
            );

        } else {

            System.out.println(
                "Leave request rejected. Limit exceeded."
            );
        }
    }
}


// STEP 5: CLIENT

public class ChainDemo {

    public static void main(String[] args) {

        // Handlers ke objects.
        LeaveHandler manager = new Manager();
        LeaveHandler senior = new SeniorManager();
        LeaveHandler director = new Director();

        // Chain create kar rahe hain.
        manager.setNext(senior);
        senior.setNext(director);

        // Request chain ke first handler ko bhejo.
        System.out.println("Request 1: 1 day leave");
        manager.handleRequest(1);

        System.out.println("\nRequest 2: 4 days leave");
        manager.handleRequest(4);

        System.out.println("\nRequest 3: 8 days leave");
        manager.handleRequest(8);

        System.out.println("\nRequest 4: 15 days leave");
        manager.handleRequest(15);
    }
}
