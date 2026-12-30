
public class StrategyNotes {

    // =====================================================
    // 1. STRATEGY INTERFACE
    // =====================================================

    // Common interface for all payment algorithms.
    // Har payment class is interface ko implement karegi.

    interface PaymentStrategy {

        void pay(double amount);
    }


    // =====================================================
    // 2. CONCRETE STRATEGY - UPI
    // =====================================================

    static class UpiPayment implements PaymentStrategy {

        @Override
        public void pay(double amount) {

            System.out.println(
                "Payment using UPI: Rs. " + amount
            );
        }
    }


    // =====================================================
    // 3. CONCRETE STRATEGY - CREDIT CARD
    // =====================================================

    static class CardPayment implements PaymentStrategy {

        @Override
        public void pay(double amount) {

            System.out.println(
                "Payment using Credit Card: Rs. " + amount
            );
        }
    }


    // =====================================================
    // 4. CONCRETE STRATEGY - NET BANKING
    // =====================================================

    static class NetBankingPayment implements PaymentStrategy {

        @Override
        public void pay(double amount) {

            System.out.println(
                "Payment using Net Banking: Rs. " + amount
            );
        }
    }


    // =====================================================
    // 5. CONTEXT CLASS
    // =====================================================

    // Context ko nahi pata ki payment kaise execute hogi.
    // Context sirf interface ke through payment call karega.

    static class PaymentContext {

        private PaymentStrategy strategy;

        // Runtime par payment strategy change kar sakte hain.
        public void setStrategy(PaymentStrategy strategy) {

            this.strategy = strategy;
        }

        public void checkout(double amount) {

            if (strategy == null) {
                throw new IllegalStateException(
                    "Payment strategy not selected!"
                );
            }

            // Selected strategy ka pay() execute hoga.
            strategy.pay(amount);
        }
    }


    // =====================================================
    // 6. MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        // User selects UPI.
        context.setStrategy(new UpiPayment());
        context.checkout(1000);

        // User changes payment method to Card.
        context.setStrategy(new CardPayment());
        context.checkout(2000);

        // User changes payment method to Net Banking.
        context.setStrategy(new NetBankingPayment());
        context.checkout(3000);
    }
}
