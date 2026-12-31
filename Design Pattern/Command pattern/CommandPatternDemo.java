
// COMMAND DESIGN PATTERN
// Behavioral Design Pattern

// Simple meaning:
// Kisi action/request ko ek separate object bana dena.

// Example: TV Remote
// Remote button press -> Command execute -> TV ON/OFF


// ==========================================
// 1. COMMAND INTERFACE
// ==========================================

// Command interface ek common contract hai.
// Har command ke andar execute() method hona chahiye.

interface Command {

    void execute();
}


// ==========================================
// 2. RECEIVER
// ==========================================

// Receiver actual kaam perform karta hai.
// Hamare example mein TV actual device hai.

class TV {

    public void turnOn() {

        System.out.println("TV is ON");
    }

    public void turnOff() {

        System.out.println("TV is OFF");
    }
}


// ==========================================
// 3. CONCRETE COMMAND - TV ON
// ==========================================

// Ye class TV ON karne ka command hai.
// Ye Command interface ko implement karti hai.

class TurnOnCommand implements Command {

    // TV ka reference store karenge.
    private TV tv;

    // Constructor ke through TV object receive karenge.
    public TurnOnCommand(TV tv) {

        this.tv = tv;
    }

    // Jab execute() call hoga tab TV ON hoga.
    @Override
    public void execute() {

        tv.turnOn();
    }
}


// ==========================================
// 4. CONCRETE COMMAND - TV OFF
// ==========================================

// Ye class TV OFF karne ka command hai.

class TurnOffCommand implements Command {

    private TV tv;

    public TurnOffCommand(TV tv) {

        this.tv = tv;
    }

    @Override
    public void execute() {

        tv.turnOff();
    }
}


// ==========================================
// 5. INVOKER
// ==========================================

// Invoker command ko execute karwata hai.
// Hamare example mein RemoteControl Invoker hai.

// Important:
// Remote ko nahi pata ki TV ON hoga ya OFF.
// Remote sirf execute() call karta hai.

class RemoteControl {

    // Command interface ka reference.
    // Ismein koi bhi command assign kar sakte hain.
    private Command command;

    // Remote ko command assign karne ke liye.
    public void setCommand(Command command) {

        this.command = command;
    }

    // Button press karne par assigned command execute hoga.
    public void pressButton() {

        if (command != null) {

            command.execute();

        }
    }
}


// ==========================================
// 6. CLIENT
// ==========================================

// Client sabhi objects ko create aur connect karta hai.
// Main method hamara Client hai.

public class CommandPatternDemo {

    public static void main(String[] args) {

        // STEP 1: Receiver object create kiya.
        TV tv = new TV();


        // STEP 2: Concrete Commands create kiye.

        // TV ON command
        Command onCommand = new TurnOnCommand(tv);

        // TV OFF command
        Command offCommand = new TurnOffCommand(tv);


        // STEP 3: Invoker object create kiya.
        RemoteControl remote = new RemoteControl();


        // STEP 4: Remote mein ON command assign kiya.
        remote.setCommand(onCommand);

        // Button press -> TV ON
        remote.pressButton();


        // STEP 5: Ab OFF command assign kiya.
        remote.setCommand(offCommand);

        // Button press -> TV OFF
        remote.pressButton();

    }
}


// ==========================================
// OUTPUT
// ==========================================

// TV is ON
// TV is OFF
