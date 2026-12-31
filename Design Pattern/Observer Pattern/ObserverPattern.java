import java.util.*;

// Observer interface
// Jo bhi observer hoga usko update() implement karna padega.
interface Observer {
    void update(String videoName);
}

// Subject interface
// Subject observers ko manage karega.
interface Subject {

    void subscribe(Observer observer);

    void unsubscribe(Observer observer);

    void notifyObservers(String videoName);
}

// Concrete Subject
// YouTube channel
class YouTubeChannel implements Subject {

    private List<Observer> subscribers = new ArrayList<>();

    // Subscriber add karna
    @Override
    public void subscribe(Observer observer) {
        subscribers.add(observer);
        System.out.println("Subscriber added!");
    }

    // Subscriber remove karna
    @Override
    public void unsubscribe(Observer observer) {
        subscribers.remove(observer);
        System.out.println("Subscriber removed!");
    }

    // Sabhi subscribers ko notify karna
    @Override
    public void notifyObservers(String videoName) {

        for (Observer observer : subscribers) {
            observer.update(videoName);
        }
    }

    // New video upload
    public void uploadVideo(String videoName) {

        System.out.println("\nNew Video Uploaded: " + videoName);

        // Automatically notify all subscribers
        notifyObservers(videoName);
    }
}

// Concrete Observer 1
class User implements Observer {

    private String name;

    User(String name) {
        this.name = name;
    }

    @Override
    public void update(String videoName) {

        System.out.println(
            name + " received notification: " + videoName
        );
    }
}

// Main class
public class ObserverPattern {

    public static void main(String[] args) {

        // Subject create
        YouTubeChannel channel = new YouTubeChannel();

        // Observers create
        Observer user1 = new User("Rahul");
        Observer user2 = new User("Aman");
        Observer user3 = new User("Jagjit");

        // Subscribe
        channel.subscribe(user1);
        channel.subscribe(user2);
        channel.subscribe(user3);

        // Video upload
        channel.uploadVideo("Java Design Patterns");

        // Unsubscribe
        channel.unsubscribe(user2);

        // Another video upload
        channel.uploadVideo("System Design Tutorial");
    }
}