
public class SingletonNote {

    // =====================================================
    // 1. EAGER INITIALIZATION SINGLETON
    // =====================================================

    static class EagerSingleton {

        // Class load hote hi object create ho jayega.
        // Static variable mein single object store hoga.
        private static final EagerSingleton instance = new EagerSingleton();

        // Private constructor: outside class new nahi kar sakti.
        private EagerSingleton() {
            System.out.println("Eager Object Created");
        }

        // Object access karne ka public method.
        public static EagerSingleton getInstance() {
            return instance;
        }
    }

    // =====================================================
    // 2. LAZY INITIALIZATION SINGLETON
    // =====================================================

    static class LazySingleton {

        // Starting mein object null hai.
        private static LazySingleton instance;

        private LazySingleton() {
            System.out.println("Lazy Object Created");
        }

        // First call par object create hoga.
        public static LazySingleton getInstance() {

            if (instance == null) {
                instance = new LazySingleton();
            }

            return instance;
        }
    }

    // =====================================================
    // 3. THREAD-SAFE LAZY SINGLETON
    // =====================================================

    static class ThreadSafeSingleton {

        private static ThreadSafeSingleton instance;

        private ThreadSafeSingleton() {
            System.out.println("Thread Safe Object Created");
        }

        // synchronized ki wajah se ek time par
        // sirf ek thread method execute karega.
        public static synchronized ThreadSafeSingleton getInstance() {

            if (instance == null) {
                instance = new ThreadSafeSingleton();
            }

            return instance;
        }
    }

    // =====================================================
    // 4. DOUBLE CHECKED LOCKING SINGLETON
    // =====================================================

    static class DoubleCheckSingleton {

        // volatile visibility aur instruction reordering
        // related problems prevent karne mein help karta hai.
        private static volatile DoubleCheckSingleton instance;

        private DoubleCheckSingleton() {
            System.out.println("Double Check Object Created");
        }

        public static DoubleCheckSingleton getInstance() {

            // First check: unnecessary synchronization avoid.
            if (instance == null) {

                synchronized (DoubleCheckSingleton.class) {

                    // Second check: another thread may have
                    // already created the object.
                    if (instance == null) {
                        instance = new DoubleCheckSingleton();
                    }
                }
            }

            return instance;
        }
    }

    // =====================================================
    // 5. BILL PUGH SINGLETON (STATIC INNER CLASS)
    // =====================================================

    static class BillPughSingleton {

        private BillPughSingleton() {
            System.out.println("Bill Pugh Object Created");
        }

        // JVM class initialization thread-safe hoti hai.
        private static class Holder {
            private static final BillPughSingleton INSTANCE =
                    new BillPughSingleton();
        }

        public static BillPughSingleton getInstance() {
            return Holder.INSTANCE;
        }
    }

    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        System.out.println("===== EAGER =====");

        EagerSingleton e1 = EagerSingleton.getInstance();
        EagerSingleton e2 = EagerSingleton.getInstance();

        System.out.println(e1 == e2); // true


        System.out.println("\n===== LAZY =====");

        LazySingleton l1 = LazySingleton.getInstance();
        LazySingleton l2 = LazySingleton.getInstance();

        System.out.println(l1 == l2); // true


        System.out.println("\n===== THREAD SAFE =====");

        ThreadSafeSingleton t1 = ThreadSafeSingleton.getInstance();
        ThreadSafeSingleton t2 = ThreadSafeSingleton.getInstance();

        System.out.println(t1 == t2); // true


        System.out.println("\n===== DOUBLE CHECK =====");

        DoubleCheckSingleton d1 =
                DoubleCheckSingleton.getInstance();

        DoubleCheckSingleton d2 =
                DoubleCheckSingleton.getInstance();

        System.out.println(d1 == d2); // true


        System.out.println("\n===== BILL PUGH =====");

        BillPughSingleton b1 = BillPughSingleton.getInstance();
        BillPughSingleton b2 = BillPughSingleton.getInstance();

        System.out.println(b1 == b2); // true
    }
}
