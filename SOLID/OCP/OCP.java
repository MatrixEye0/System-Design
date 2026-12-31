package SOLID.OCP;


/*
O - OPEN/CLOSED PRINCIPLE (OCP)

Purpose:
Existing code ko modify kiye bina
new functionality add kar paana.

Example:
Payment System.

Kal UPI add karna hai.
Parso PayPal add karna hai.

Bad Design:
if-else ya switch mein har baar
new payment type add karna.

Good Design:
Payment interface banao.
Har payment type apni implementation dega.
*/

// 1. Common Payment interface
interface Payment {

    void pay(double amount);
}

// 2. Credit Card Payment
class CreditCardPayment implements Payment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "Paid " + amount + " using Credit Card"
        );
    }
}

// 3. UPI Payment
class UPIPayment implements Payment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "Paid " + amount + " using UPI"
        );
    }
}

// 4. PayPal Payment
class PayPalPayment implements Payment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "Paid " + amount + " using PayPal"
        );
    }
}

// 5. Payment Service
// Ye class kisi specific payment type par dependent nahi hai.
class PaymentService {

    public void makePayment(Payment payment, double amount) {

        payment.pay(amount);
    }
}

// Main class
public class OCP {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        Payment creditCard = new CreditCardPayment();

        Payment upi = new UPIPayment();

        Payment paypal = new PayPalPayment();

        service.makePayment(creditCard, 1000);

        service.makePayment(upi, 2000);

        service.makePayment(paypal, 3000);
    }
}

