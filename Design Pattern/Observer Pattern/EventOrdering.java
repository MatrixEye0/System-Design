// Java Video aur Python Video upload hui, lekin asynchronous execution mein Python ka notification pehle aa sakta hai.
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
            name + " received: " + message
        );
    }
}

class YouTubeChannel {

    // Single thread executor tasks ko FIFO order mein
    // sequentially execute karta hai.
    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final Observer observer;

    YouTubeChannel(Observer observer) {
        this.observer = observer;
    }

    public void uploadVideo(String videoName) {

        // Tasks submission order mein execute honge.
        executor.submit(() -> {
            observer.update(videoName);
        });
    }

    public void shutdown() {

        executor.shutdown();

        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}

public class EventOrdering {

    public static void main(String[] args) {

        Observer user = new User("Jagjit");

        YouTubeChannel channel = new YouTubeChannel(user);

        // Event 1
        channel.uploadVideo("Java Video");

        // Event 2
        channel.uploadVideo("Python Video");

        // Event 3
        channel.uploadVideo("System Design Video");

        channel.shutdown();
    }
}
