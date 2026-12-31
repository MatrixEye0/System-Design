
/*
DECORATOR DESIGN PATTERN

Purpose:
Existing object mein dynamically new functionality add karna.

Example:
Coffee + Milk + Chocolate
*/

// 1. Component Interface
// Sabhi coffee classes ka common contract.
interface Coffee {

    String getDescription();

    double getCost();
}

// 2. Concrete Component
// Basic coffee implementation.
class SimpleCoffee implements Coffee {

    @Override
    public String getDescription() {
        return "Simple Coffee";
    }

    @Override
    public double getCost() {
        return 100;
    }
}

// 3. Base Decorator
// Original Coffee ka reference store karega.
// Ye bhi Coffee interface implement karta hai.
abstract class CoffeeDecorator implements Coffee {

    protected Coffee coffee;

    CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

// 4. Concrete Decorator: Milk
// Existing coffee mein milk add karega.
class MilkDecorator extends CoffeeDecorator {

    MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Milk";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 20;
    }
}

// 5. Concrete Decorator: Chocolate
// Existing coffee mein chocolate add karega.
class ChocolateDecorator extends CoffeeDecorator {

    ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Chocolate";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 30;
    }
}

// 6. Concrete Decorator: Whipped Cream
class CreamDecorator extends CoffeeDecorator {

    CreamDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Whipped Cream";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 25;
    }
}

// Main Class
public class DecoratorPattern {

    public static void main(String[] args) {

        // Original object
        Coffee coffee = new SimpleCoffee();

        System.out.println(coffee.getDescription());
        System.out.println(coffee.getCost());

        // Milk add kiya
        coffee = new MilkDecorator(coffee);

        // Chocolate add ki
        coffee = new ChocolateDecorator(coffee);

        // Cream add ki
        coffee = new CreamDecorator(coffee);

        System.out.println("\nFinal Coffee:");
        System.out.println(coffee.getDescription());

        System.out.println("Total Cost: " + coffee.getCost());
    }
}
// 1. New MilkDecorator object create hota hai.
// 2. Uske andar purana coffee object store hota hai.
// 3. coffee reference ab MilkDecorator ko point karta hai.