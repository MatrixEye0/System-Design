package SOLID.ISP;


/*
I - INTERFACE SEGREGATION PRINCIPLE (ISP)

Purpose:
Class ko unnecessary methods implement karne ke liye
force nahi karna chahiye.

Bad Design:
Ek interface mein:
print()
scan()
fax()

Problem:
SimplePrinter ko bhi scan() aur fax() implement karna padega.

Good Design:
Small aur focused interfaces banao.
*/

// 1. Print interface
interface Print {

    void print();
}

// 2. Scan interface
interface Scan {

    void scan();
}

// 3. Fax interface
interface Fax {

    void fax();
}

// 4. Simple Printer
// Isko sirf print functionality chahiye.
class SimplePrinter implements Print {

    @Override
    public void print() {

        System.out.println("Printing document...");
    }
}

// 5. Advanced Printer
// Isko print, scan aur fax teeno chahiye.
class AdvancedPrinter implements Print, Scan, Fax {

    @Override
    public void print() {

        System.out.println("Printing document...");
    }

    @Override
    public void scan() {

        System.out.println("Scanning document...");
    }

    @Override
    public void fax() {

        System.out.println("Sending fax...");
    }
}

// Main class
public class ISP {

    public static void main(String[] args) {

        SimplePrinter simple = new SimplePrinter();

        simple.print();

        AdvancedPrinter advanced = new AdvancedPrinter();

        advanced.print();

        advanced.scan();

        advanced.fax();
    }
}

