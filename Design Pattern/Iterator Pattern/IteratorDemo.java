
/*
    ITERATOR DESIGN PATTERN
    Category: Behavioral Design Pattern

    Example: Student Collection

    Iterator collection ke elements ko
    one-by-one access karne deta hai.

    Internal implementation hide rehti hai.
*/


// STEP 1: ITERATOR INTERFACE

interface Iterator {

    // Check karega next element available hai ya nahi
    boolean hasNext();

    // Next element return karega
    String next();
}


// STEP 2: CONTAINER INTERFACE

interface StudentCollection {

    // Iterator object provide karega
    Iterator createIterator();
}


// STEP 3: CONCRETE COLLECTION

class StudentList implements StudentCollection {

    // Internal data storage
    private String[] students;

    StudentList(String[] students) {
        this.students = students;
    }

    // Custom iterator return karna

    @Override
    public Iterator createIterator() {

        return new StudentIterator(students);
    }


    // STEP 4: CONCRETE ITERATOR

    private static class StudentIterator implements Iterator {

        private String[] students;

        // Current position track karega
        private int index = 0;

        StudentIterator(String[] students) {

            this.students = students;
        }

        // Check next element available hai ya nahi

        @Override
        public boolean hasNext() {

            return index < students.length;
        }

        // Current element return karke
        // index ko next position par move karega

        @Override
        public String next() {

            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }

            return students[index++];
        }
    }
}


// STEP 5: CLIENT

public class IteratorDemo {

    public static void main(String[] args) {

        // Students collection create

        String[] data = {
            "Rahul",
            "Aman",
            "Jagjit",
            "Rohit"
        };

        StudentCollection collection =
                new StudentList(data);


        // Iterator object create

        Iterator iterator =
                collection.createIterator();


        // One-by-one elements access

        while (iterator.hasNext()) {

            System.out.println(iterator.next());
        }
    }
}
