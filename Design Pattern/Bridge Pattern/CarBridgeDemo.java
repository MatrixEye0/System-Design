
/*
   BRIDGE DESIGN PATTERN
   Example: Car + Engine

   Car aur Engine ko independently extend kar sakte hain.
*/


// STEP 1: IMPLEMENTOR
// Engine ka common interface.
// Petrol aur Diesel dono isko implement karenge.

interface Engine {

    void start();

    void stop();
}


// STEP 2: CONCRETE IMPLEMENTOR - PETROL ENGINE

class PetrolEngine implements Engine {

    @Override
    public void start() {
        System.out.println("Petrol Engine Started");
    }

    @Override
    public void stop() {
        System.out.println("Petrol Engine Stopped");
    }
}


// STEP 3: CONCRETE IMPLEMENTOR - DIESEL ENGINE

class DieselEngine implements Engine {

    @Override
    public void start() {
        System.out.println("Diesel Engine Started");
    }

    @Override
    public void stop() {
        System.out.println("Diesel Engine Stopped");
    }
}


// STEP 4: ABSTRACTION
// Car ke paas Engine ka reference hai.
// YAHI BRIDGE HAI!

abstract class Car {

    protected Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public abstract void drive();

    public void stop() {
        engine.stop();
    }
}


// STEP 5: REFINED ABSTRACTION - SEDAN

class Sedan extends Car {

    public Sedan(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {

        System.out.println("Driving Sedan");

        // Jo engine constructor mein mila,
        // uska start method call hoga.

        engine.start();
    }
}


// STEP 6: REFINED ABSTRACTION - SUV

class SUV extends Car {

    public SUV(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {

        System.out.println("Driving SUV");

        engine.start();
    }
}


// STEP 7: CLIENT

public class CarBridgeDemo {

    public static void main(String[] args) {

        // Sedan + Petrol Engine
        Car car1 = new Sedan(new PetrolEngine());

        car1.drive();
        car1.stop();


        System.out.println("------------------");


        // Sedan + Diesel Engine
        Car car2 = new Sedan(new DieselEngine());

        car2.drive();
        car2.stop();


        System.out.println("------------------");


        // SUV + Petrol Engine
        Car car3 = new SUV(new PetrolEngine());

        car3.drive();
        car3.stop();


        System.out.println("------------------");


        // SUV + Diesel Engine
        Car car4 = new SUV(new DieselEngine());

        car4.drive();
        car4.stop();
    }
}
