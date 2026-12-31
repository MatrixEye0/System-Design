package SOLID.SRP;

/* 
S - SINGLE RESPONSIBILITY PRINCIPLE (SRP)

Purpose:
Ek class ki sirf ONE responsibility honi chahiye.

Bad Design:
Ek Invoice class:
1. Invoice calculate kare.
2. Database mein save kare.
3. Invoice print kare.

Problem:
Agar database ya printing ka logic change hua,
to Invoice class ko bhi modify karna padega.

Good Design:
Har responsibility ke liye separate class.
*/

// 1. Invoice class
// Responsibility: Invoice ka data aur calculation.
class Invoice {

    private String item;
    private double price;
    private int quantity;

    Invoice(String item, double price, int quantity) {
        this.item = item;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateTotal() {
        return price * quantity;
    }

    public String getItem() {
        return item;
    }
}

// 2. InvoicePrinter class
// Responsibility: Invoice print karna.
class InvoicePrinter {

    public void print(Invoice invoice) {

        System.out.println("Item: " + invoice.getItem());

        System.out.println(
            "Total: " + invoice.calculateTotal()
        );
    }
}

// 3. InvoiceRepository class
// Responsibility: Invoice ko database mein save karna.
class InvoiceRepository {

    public void save(Invoice invoice) {

        // Real application mein yahan DB query hogi.
        System.out.println("Invoice saved to database.");
    }
}

// Main class
public class SRP {

    public static void main(String[] args) {

        Invoice invoice =
            new Invoice("Laptop", 50000, 2);

        InvoicePrinter printer = new InvoicePrinter();

        InvoiceRepository repository =
            new InvoiceRepository();

        printer.print(invoice);

        repository.save(invoice);
    }
}
