
/*
   TEMPLATE METHOD DESIGN PATTERN
   Category: Behavioral Design Pattern

   Example: Different types of Tea banana.
*/


// STEP 1: ABSTRACT CLASS

abstract class Tea {

    // TEMPLATE METHOD
    // Ye complete process ka order decide karta hai.
    // final lagane se child class ise override nahi kar sakti.

    public final void prepareTea() {

        boilWater();

        addIngredients();

        pourInCup();

        addCondiments();

        System.out.println("Tea is ready!\n");
    }

    // COMMON METHOD
    // Har tea ke liye same rahega.

    private void boilWater() {
        System.out.println("Water is boiling...");
    }

    // ABSTRACT METHOD
    // Har tea apne according ingredients add karegi.

    protected abstract void addIngredients();


    // COMMON METHOD
    // Har tea ke liye same rahega.

    private void pourInCup() {
        System.out.println("Pouring tea into cup...");
    }


    // HOOK METHOD
    // Default implementation diya hai.
    // Child class chahe toh override kar sakti hai.

    protected void addCondiments() {
        // Default: Nothing extra
    }
}


// STEP 2: CONCRETE CLASS 1

class NormalTea extends Tea {

    @Override
    protected void addIngredients() {
        System.out.println("Adding normal tea leaves...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Adding sugar and milk...");
    }
}


// STEP 3: CONCRETE CLASS 2

class GreenTea extends Tea {

    @Override
    protected void addIngredients() {
        System.out.println("Adding green tea leaves...");
    }

    // Green Tea mein addCondiments override nahi kiya.
    // Isliye parent ka default empty method execute hoga.
}


// STEP 4: CONCRETE CLASS 3

class MasalaTea extends Tea {

    @Override
    protected void addIngredients() {
        System.out.println("Adding tea leaves and masala...");
    }

    @Override
    protected void addCondiments() {
        System.out.println("Adding milk, sugar and ginger...");
    }
}


// STEP 5: CLIENT

public class Template {

    public static void main(String[] args) {

        Tea normal = new NormalTea();

        Tea green = new GreenTea();

        Tea masala = new MasalaTea();


        System.out.println("NORMAL TEA");
        normal.prepareTea();


        System.out.println("GREEN TEA");
        green.prepareTea();


        System.out.println("MASALA TEA");
        masala.prepareTea();
    }
}
