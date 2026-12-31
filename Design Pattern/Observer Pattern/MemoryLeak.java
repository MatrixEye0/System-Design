// Subject apni observer list mein objects ke references hold karta hai. User application se chala gaya, lekin observer unsubscribe nahi hua.
import java.lang.ref.WeakReference;
import java.util.*;

interface Observer {
    void update(String message);
}

class User implements Observer {

    private String name;

    User(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

class YouTubeChannel {

    // WeakReference observer ko strongly retain nahi karti.
    private final List<WeakReference<Observer>> observers =
            new ArrayList<>();

    public synchronized void subscribe(Observer observer) {

        observers.add(new WeakReference<>(observer));
    }

    public synchronized void unsubscribe(Observer observer) {

        observers.removeIf(reference -> {

            Observer existing = reference.get();

            // Dead references ya requested observer remove karo.
            return existing == null || existing == observer;
        });
    }

    public synchronized void notifyObservers(String message) {

        Iterator<WeakReference<Observer>> iterator =
                observers.iterator();

        while (iterator.hasNext()) {

            WeakReference<Observer> reference = iterator.next();

            Observer observer = reference.get();

            if (observer == null) {

                // GC ne object remove kar diya ho toh
                // stale reference list se remove kar do.
                iterator.remove();

            } else {

                observer.update(message);
            }
        }
    }
}

public class MemoryLeak {

    public static void main(String[] args) {

        YouTubeChannel channel = new YouTubeChannel();

        // Strong reference maintain kar rahe hain.
        User user1 = new User("Rahul");

        channel.subscribe(user1);

        channel.notifyObservers("Java Video");

        // User unsubscribe kar raha hai.
        channel.unsubscribe(user1);

        // Strong reference bhi release kar rahe hain.
        user1 = null;

        channel.notifyObservers("Python Video");

        System.out.println("Notification completed.");
    }
}
