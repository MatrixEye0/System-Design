// Agar ek observer notification process karne mein 5 seconds leta hai, toh synchronous notification mein next observer ko wait karna padega.
import java.util.*;
import java.util.concurrent.*;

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

        System.out.println(
            Thread.currentThread().getName()
            + " -> " + name + " received " + message
        );

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class YouTubeChannel {

    private final List<Observer> observers = new ArrayList<>();

    // 3 worker threads ka pool
    private final ExecutorService executor =
            Executors.newFixedThreadPool(3);

    public synchronized void subscribe(Observer observer) {
        observers.add(observer);
    }

    public synchronized void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String message) {

        // Snapshot banaya taaki iteration safe rahe.
        List<Observer> snapshot;

        synchronized (this) {
            snapshot = new ArrayList<>(observers);
        }

        // Har observer ke liye background task submit hoga.
        for (Observer observer : snapshot) {

            executor.submit(() -> {
                observer.update(message);
            });
        }
    }

    public void shutdown() {

        // New tasks accept nahi karega.
        executor.shutdown();

        try {
            // Existing tasks complete hone ka wait.
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }

        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}

public class AsyncNotification {

    public static void main(String[] args) {

        YouTubeChannel channel = new YouTubeChannel();

        channel.subscribe(new User("Rahul"));
        channel.subscribe(new User("Aman"));
        channel.subscribe(new User("Jagjit"));

        channel.notifyObservers("Java Design Patterns");

        // Tasks complete hone ke baad shutdown.
        channel.shutdown();
    }
}
