// Multiple threads simultaneously observers ko add, remove aur notify kar rahe hain. Normal ArrayList use karne par concurrency issues aa sakte hain.
import java.util.concurrent.CopyOnWriteArrayList;

// Observer interface
interface Observer {
    void update(String message);
}

// Concrete Observer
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

// Subject
class YouTubeChannel {

    // CopyOnWriteArrayList thread-safe collection hai.
    // Read ke time snapshot milta hai.
    // Write ke time internal array ki copy create hoti hai.
    private final CopyOnWriteArrayList<Observer> observers =
            new CopyOnWriteArrayList<>();

    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {

        // Multiple threads safely iterate kar sakte hain.
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}

public class ThreadSafety {

    public static void main(String[] args) {

        YouTubeChannel channel = new YouTubeChannel();

        // Thread 1: Subscribers add karna
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 100; i++) {
                channel.subscribe(new User("User" + i));
            }
        });

        // Thread 2: Notification bhejna
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 100; i++) {
                channel.notifyObservers("New Video!");
            }
        });

        t1.start();
        t2.start();
    }
}
