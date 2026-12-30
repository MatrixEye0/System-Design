
import java.io.*;
import java.lang.reflect.Constructor;

// =========================================================
// SINGLETON CLASS
// =========================================================

class MySingleton implements Serializable, Cloneable {

    private static final long serialVersionUID = 1L;

    private static final MySingleton instance = new MySingleton();

    private MySingleton() {
        // Reflection attack se bachne ke liye.
        if (instance != null) {
            throw new RuntimeException("Singleton object already exists!" );
        }
    }

    public static MySingleton getInstance() {
        return instance;
    }

    // Serialization attack se bachne ke liye.
    // Deserialization par existing object return hoga.
    protected Object readResolve() {
        return instance;
    }

    // Cloning attack se bachne ke liye.
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return instance;
    }
}


// =========================================================
// MAIN CLASS
// =========================================================

public class BreakingSingleton {

    public static void main(String[] args) throws Exception {

        MySingleton obj1 = MySingleton.getInstance();

        // =================================================
        // 1. REFLECTION ATTACK
        // =================================================

        System.out.println("===== REFLECTION =====");

        try {

            Constructor<MySingleton> constructor =
                    MySingleton.class.getDeclaredConstructor();

            // Private constructor ko accessible bana diya.
            constructor.setAccessible(true);

            // New object create karne ki koshish.
            MySingleton obj2 = constructor.newInstance();

            System.out.println(obj1 == obj2);

        } catch (Exception e) {

            System.out.println(
                    "Reflection Attack Prevented: " + e.getCause()
            );
        }


        // =================================================
        // 2. SERIALIZATION ATTACK
        // =================================================

        System.out.println("\n===== SERIALIZATION =====");

        // Object ko file mein save karna.
        try {

            ObjectOutputStream out = new ObjectOutputStream( new FileOutputStream("singleton.txt"));

            out.writeObject(obj1);
            out.close();

            // File se object read karna.
            ObjectInputStream in = new ObjectInputStream( new FileInputStream("singleton.txt")  );

            MySingleton obj2 = (MySingleton) in.readObject();

            in.close();

            // readResolve ki wajah se true.
            System.out.println(obj1 == obj2);

        } catch (Exception e) {
            e.printStackTrace();
        }


        // =================================================
        // 3. CLONING ATTACK
        // =================================================

        System.out.println("\n===== CLONING =====");

        try {

            // Clone method call karna.
            MySingleton obj2 = (MySingleton) obj1.clone();

            // clone() existing instance return karega.
            System.out.println(obj1 == obj2);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
