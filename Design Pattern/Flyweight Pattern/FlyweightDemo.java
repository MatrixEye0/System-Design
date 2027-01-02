
// IMPORT STATEMENT
// Import hamesha class/interface declarations se pehle likhte hain.

import java.util.*;


/*
    FLYWEIGHT DESIGN PATTERN

    Category: Structural Design Pattern

    Example: Game Tree System

    Intrinsic State:
    type, color, texture (shared)

    Extrinsic State:
    x, y position (unique)

    Goal:
    Same type ke objects ko baar-baar
    create karne ki jagah share karna.
*/


// STEP 1: FLYWEIGHT INTERFACE

interface Tree {

    void display(int x, int y);
}


// STEP 2: CONCRETE FLYWEIGHT

class TreeType implements Tree {

    // Intrinsic State: Shared properties

    private String type;
    private String color;
    //private String texture;

    TreeType(String type, String color, String texture) {

        this.type = type;
        this.color = color;
       // this.texture = texture;

        System.out.println("Creating TreeType: " + type);
    }

    @Override
    public void display(int x, int y) {

        // Extrinsic State: Unique position

        System.out.println(
            type + " | " + color +
            " | Position: (" + x + "," + y + ")"
        );
    }
}


// STEP 3: FLYWEIGHT FACTORY

class TreeFactory {

    // Shared objects ko cache mein store karenge.

    private static final Map<String, TreeType> treeTypes =
            new HashMap<>();

    public static TreeType getTreeType(
        String type,
        String color,
        String texture
    ) {

        String key = type + "_" + color + "_" + texture;

        // Existing object return karo.

        if (treeTypes.containsKey(key)) {

            return treeTypes.get(key);
        }

        // Nahi mila toh new object create karo.

        TreeType newType =
                new TreeType(type, color, texture);

        treeTypes.put(key, newType);

        return newType;
    }

    public static int getTotalTypes() {

        return treeTypes.size();
    }
}


// STEP 4: CLIENT / MAIN CLASS

public class FlyweightDemo {

    public static void main(String[] args) {

        // First Oak object create hoga.

        TreeType oak1 = TreeFactory.getTreeType(
            "Oak", "Green", "OakTexture"
        );

        oak1.display(10, 20);


        // Existing Oak object reuse hoga.

        TreeType oak2 = TreeFactory.getTreeType(
            "Oak", "Green", "OakTexture"
        );

        oak2.display(50, 80);


        // Same object reuse hoga.

        TreeType oak3 = TreeFactory.getTreeType(
            "Oak", "Green", "OakTexture"
        );

        oak3.display(100, 40);


        // Different type: New object.

        TreeType pine = TreeFactory.getTreeType(
            "Pine", "DarkGreen", "PineTexture"
        );

        pine.display(30, 60);


        // Object sharing check.

        System.out.println(
            "oak1 == oak2 : " + (oak1 == oak2)
        );

        System.out.println(
            "oak2 == oak3 : " + (oak2 == oak3)
        );

        System.out.println(
            "Total TreeType Objects: " +
            TreeFactory.getTotalTypes()
        );
    }
}
