
/*
   PROXY DESIGN PATTERN
   Category: Structural Design Pattern

   Example: Image Viewer
*/


// STEP 1: SUBJECT
// Proxy aur RealImage dono same interface implement karenge.

interface Image {
    void display();
}


// STEP 2: REAL SUBJECT
// Actual image load aur display karne ki responsibility.

class RealImage implements Image {

    private String filename;

    public RealImage(String filename) {
        this.filename = filename;

        loadImageFromDisk();
    }

    private void loadImageFromDisk() {

        System.out.println(
            "Loading image from disk: " + filename
        );
    }

    @Override
    public void display() {

        System.out.println(
            "Displaying image: " + filename
        );
    }
}


// STEP 3: PROXY
// Ye actual image object ko control karega.

class ProxyImage implements Image {

    private String filename;

    // Initially actual object create nahi hua.
    private RealImage realImage;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {

        // First time request aayi toh actual object create karo.
        if (realImage == null) {

            realImage = new RealImage(filename);
        }

        // Actual image ko display karwao.
        realImage.display();
    }
}


// STEP 4: CLIENT

public class ProxyDemo {

    public static void main(String[] args) {

        // Sirf Proxy object create hoga.
        // Actual image abhi load nahi hogi.

        Image image = new ProxyImage("Java.png");

        System.out.println("Image object created.");

        System.out.println("User opens image:");

        image.display();

        System.out.println("\nUser opens image again:");

        image.display();
    }
}
