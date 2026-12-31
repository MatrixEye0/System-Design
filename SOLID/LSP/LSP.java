package SOLID.LSP;
/*
L - LISKOV SUBSTITUTION PRINCIPLE (LSP)

Purpose:
Child class ko parent class ki jagah use karne par
program ka behavior break nahi hona chahiye.

Bad Design:
Bird class mein fly() method bana diya.

Problem:
Ostrich bhi Bird hai, lekin Ostrich fly nahi kar sakta.

Agar Ostrich fly() ko unsupported operation bana de,
to parent class ka expected behavior break ho sakta hai.

Good Design:
Common behavior Bird mein.
Flying behavior separate interface mein.
*/

// 1. Common Bird class
abstract class Bird {

    abstract void eat();
}

// 2. FlyingBird interface
// Sirf wahi birds implement karenge jo fly kar sakte hain.
interface FlyingBird {

    void fly();
}

// 3. Sparrow
class Sparrow extends Bird implements FlyingBird {

    @Override
    void eat() {

        System.out.println("Sparrow is eating.");
    }

    @Override
    public void fly() {

        System.out.println("Sparrow is flying.");
    }
}

// 4. Ostrich
// Ostrich Bird hai, lekin FlyingBird nahi hai.
class Ostrich extends Bird {

    @Override
    void eat() {

        System.out.println("Ostrich is eating.");
    }

    public void run() {

        System.out.println("Ostrich is running.");
    }
}

// Main class
public class LSP {

    public static void main(String[] args) {

        // Parent reference child object ko hold kar sakta hai.
        Bird bird1 = new Sparrow();

        Bird bird2 = new Ostrich();

        bird1.eat();

        bird2.eat();

        // Sparrow ko FlyingBird ki tarah use kar sakte hain.
        FlyingBird flyingBird = new Sparrow();

        flyingBird.fly();

        // Ostrich ko fly karne ke liye force nahi kiya.
        Ostrich ostrich = new Ostrich();

        ostrich.run();
    }
}
