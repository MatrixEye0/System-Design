
// FACADE DESIGN PATTERN
// Structural Design Pattern

// PROBLEM:
// Ek computer start karne ke liye multiple components
// ko individually call karna padta hai.
//
// 1. CPU start
// 2. Memory load
// 3. Hard Drive read
//
// Client ko itni complexity handle nahi karni chahiye.
//
// SOLUTION:
// Ek Facade class banayenge jo saare steps
// internally execute karegi.


// STEP 1: SUBSYSTEM 1
// CPU ka apna kaam hai.

class CPU {

    public void start() {
        System.out.println("CPU Started");
    }
}


// STEP 2: SUBSYSTEM 2
// Memory ka apna kaam hai.

class Memory {

    public void load() {
        System.out.println("Memory Loaded");
    }
}


// STEP 3: SUBSYSTEM 3
// HardDrive ka apna kaam hai.

class HardDrive {

    public void read() {
        System.out.println("Hard Drive Reading Data");
    }
}


// STEP 4: FACADE CLASS
// Ye class multiple subsystem classes ko
// ek simple interface provide karti hai.
//
// Client ko CPU, Memory aur HardDrive
// individually call karne ki zarurat nahi.

class ComputerFacade {

    // Subsystem objects
    private CPU cpu;
    private Memory memory;
    private HardDrive hardDrive;

    // Constructor
    public ComputerFacade() {

        cpu = new CPU();
        memory = new Memory();
        hardDrive = new HardDrive();
    }

    // Simple method for client
    // Internally saare components execute honge.

    public void startComputer() {

        System.out.println("Starting Computer...");

        cpu.start();

        memory.load();

        hardDrive.read();

        System.out.println("Computer Started Successfully!");
    }
}


// STEP 5: CLIENT
// Client sirf Facade ko access karta hai.
// Internally kitne components hain,
// client ko unki details jaanne ki zarurat nahi.

public class FacadePatternDemo {

    public static void main(String[] args) {

        // Facade object create
        ComputerFacade computer = new ComputerFacade();

        // Single method call
        computer.startComputer();
    }
}
