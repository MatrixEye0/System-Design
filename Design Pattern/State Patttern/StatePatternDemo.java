// STATE DESIGN PATTERN
// Category: Behavioral Design Pattern

// STEP 1: STATE INTERFACE
// Har state apna behavior implement karegi.

interface VendingState {

    void insertMoney();

    void selectProduct();

    void dispense();
}


// STEP 2: CONTEXT CLASS
// VendingMachine current state ko maintain karegi.
// State change karne ki responsibility bhi isi ki hai.

class VendingMachine {

    private VendingState currentState;

    // Constructor: Initial state NoMoneyState hogi.
    public VendingMachine() {
        currentState = new NoMoneyState(this);
    }

    // Current state change karne ka method.
    public void setState(VendingState state) {
        currentState = state;
    }

    public void insertMoney() {
        currentState.insertMoney();
    }

    public void selectProduct() {
        currentState.selectProduct();
    }

    public void dispense() {
        currentState.dispense();
    }
}


// STEP 3: CONCRETE STATE 1
// NoMoneyState ka behavior.

class NoMoneyState implements VendingState {

    private VendingMachine machine;

    public NoMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    public void insertMoney() {

        System.out.println("Money inserted!");

        // State change: NoMoney -> HasMoney
        machine.setState(new HasMoneyState(machine));
    }

    public void selectProduct() {
        System.out.println("Please insert money first!");
    }

    public void dispense() {
        System.out.println("Please insert money first!");
    }
}


// STEP 4: CONCRETE STATE 2
// HasMoneyState ka behavior.

class HasMoneyState implements VendingState {

    private VendingMachine machine;

    public HasMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    public void insertMoney() {
        System.out.println("Money already inserted!");
    }

    public void selectProduct() {

        System.out.println("Product selected!");

        // State change: HasMoney -> Dispensing
        machine.setState(new DispensingState(machine));
    }

    public void dispense() {
        System.out.println("Please select a product first!");
    }
}


// STEP 5: CONCRETE STATE 3
// DispensingState ka behavior.

class DispensingState implements VendingState {

    private VendingMachine machine;

    public DispensingState(VendingMachine machine) {
        this.machine = machine;
    }

    public void insertMoney() {
        System.out.println("Wait! Product is dispensing.");
    }

    public void selectProduct() {
        System.out.println("Product is already being dispensed!");
    }

    public void dispense() {

        System.out.println("Product dispensed successfully!");

        // State change: Dispensing -> NoMoney
        machine.setState(new NoMoneyState(machine));
    }
}


// STEP 6: CLIENT
public class StatePatternDemo {

    public static void main(String[] args) {

        VendingMachine machine = new VendingMachine();

        // Initially NoMoneyState
        machine.selectProduct();

        // Insert money
        machine.insertMoney();

        // Select product
        machine.selectProduct();

        // Dispense product
        machine.dispense();

        // Machine is again in NoMoneyState
        machine.insertMoney();
    }
}