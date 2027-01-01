
import java.util.*;

// STEP 1: COMMON INTERFACE
// File aur Folder dono is interface ko implement karenge.
// Isliye dono par showDetails() call kar sakte hain.

interface FileSystem {
    void showDetails();
}


// STEP 2: LEAF
// File ek single object hai.
// Iske andar koi child nahi hota.

class File implements FileSystem {

    String name;

    File(String name) {
        this.name = name;
    }

    public void showDetails() {
        System.out.println("File: " + name);
    }
}


// STEP 3: COMPOSITE
// Folder ke andar Files bhi ho sakti hain
// aur doosre Folders bhi.

class Folder implements FileSystem {

    String name;

    // YAHAN MAIN CONCEPT HAI!
    // FileSystem type ki list mein
    // File aur Folder dono store ho sakte hain.

    List<FileSystem> children = new ArrayList<>();

    Folder(String name) {
        this.name = name;
    }

    // File ya Folder add karne ke liye.
    void add(FileSystem item) {
        children.add(item);
    }

    public void showDetails() {

        System.out.println("Folder: " + name);

        // Folder ke andar jitne bhi objects hain,
        // sab par same method call hoga.

        for (FileSystem item : children) {
            item.showDetails();
        }
    }
}


// STEP 4: CLIENT

public class CompositePattern {

    public static void main(String[] args) {

        // Individual files
        File f1 = new File("Main.java");
        File f2 = new File("Thread.java");
        File f3 = new File("App.jsx");

        // Java folder
        Folder java = new Folder("Java");

        java.add(f1);
        java.add(f2);

        // React folder
        Folder react = new Folder("React");

        react.add(f3);

        // Root folder
        Folder root = new Folder("C Drive");

        root.add(java);
        root.add(react);

        // BAS EK METHOD CALL!
        root.showDetails();
    }
}
