
// ADAPTER DESIGN PATTERN
// Structural Design Pattern

// PROBLEM:
// Client ko 5V power chahiye.
// Lekin existing system 12V power provide karta hai.
// Dono directly compatible nahi hain.

// STEP 1: TARGET INTERFACE
// Client isi interface ko samajhta hai.
// Client ko 5V power chahiye.

interface Charger {
    void charge();
}

// STEP 2: ADAPTEE (EXISTING CLASS)
// Ye existing class hai.
// Isko modify nahi karna chahte.
// Ye 12V power provide karti hai.

class OldPowerSource {

    public void provide12V() {
        System.out.println("12V power provided");
    }
}

// STEP 3: ADAPTER
// Adapter Charger interface implement karega.
// Aur OldPowerSource ka object use karega.
//
// Adapter ka kaam:
// 1. Client ki request receive karna.
// 2. Existing system ko call karna.
// 3. Required format mein output dena.

class PowerAdapter implements Charger {

    // Existing class ka object
    private OldPowerSource oldPower;

    public PowerAdapter(OldPowerSource oldPower) {
        this.oldPower = oldPower;
    }

    @Override
    public void charge() {

        // Existing system se 12V power lena
        oldPower.provide12V();

        // Client ko required 5V dena
        System.out.println("Adapter converted 12V to 5V");

        System.out.println("Mobile charging with 5V");
    }
}

// STEP 4: CLIENT
// Client ko nahi pata ki internally adapter
// kaise kaam kar raha hai.
// Client sirf Charger interface use karta hai.

public class AdapterPatternDemo {

    public static void main(String[] args) {

        // Existing system ka object
        OldPowerSource oldPower = new OldPowerSource();

        // Adapter create kiya
        Charger charger = new PowerAdapter(oldPower);

        // Client adapter ke through charge karega
        charger.charge();
    }
}
