
public class AbstractFactory {

    // =====================================================
    // 1. ABSTRACT PRODUCT A - BUTTON
    // =====================================================

    interface Button {

        void render();
    }


    // =====================================================
    // 2. ABSTRACT PRODUCT B - CHECKBOX
    // =====================================================

    interface Checkbox {

        void render();
    }


    // =====================================================
    // 3. WINDOWS CONCRETE PRODUCTS
    // =====================================================

    static class WindowsButton implements Button {

        @Override
        public void render() {

            System.out.println("Windows Button Created");
        }
    }


    static class WindowsCheckbox implements Checkbox {

        @Override
        public void render() {

            System.out.println("Windows Checkbox Created");
        }
    }


    // =====================================================
    // 4. MAC CONCRETE PRODUCTS
    // =====================================================

    static class MacButton implements Button {

        @Override
        public void render() {

            System.out.println("Mac Button Created");
        }
    }


    static class MacCheckbox implements Checkbox {

        @Override
        public void render() {

            System.out.println("Mac Checkbox Created");
        }
    }


    // =====================================================
    // 5. ABSTRACT FACTORY
    // =====================================================

    // Factory interface related products ki family define karti hai.

    interface GUIFactory {

        Button createButton();

        Checkbox createCheckbox();
    }


    // =====================================================
    // 6. WINDOWS FACTORY
    // =====================================================

    static class WindowsFactory implements GUIFactory {

        @Override
        public Button createButton() {

            return new WindowsButton();
        }

        @Override
        public Checkbox createCheckbox() {

            return new WindowsCheckbox();
        }
    }


    // =====================================================
    // 7. MAC FACTORY
    // =====================================================

    static class MacFactory implements GUIFactory {

        @Override
        public Button createButton() {

            return new MacButton();
        }

        @Override
        public Checkbox createCheckbox() {

            return new MacCheckbox();
        }
    }


    // =====================================================
    // 8. CLIENT CLASS
    // =====================================================

    static class Application {

        private Button button;
        private Checkbox checkbox;

        // Client ko concrete classes ka knowledge nahi hai.
        // Sirf abstract factory se products milte hain.

        public Application(GUIFactory factory) {

            button = factory.createButton();

            checkbox = factory.createCheckbox();
        }

        public void renderUI() {

            button.render();

            checkbox.render();
        }
    }


    // =====================================================
    // 9. MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        // Windows UI family select ki.

        GUIFactory windows = new WindowsFactory();

        Application windowsApp = new Application(windows);

        System.out.println("===== WINDOWS UI =====");

        windowsApp.renderUI();


        // Mac UI family select ki.

        GUIFactory mac = new MacFactory();

        Application macApp = new Application(mac);

        System.out.println("\n===== MAC UI =====");

        macApp.renderUI();
    }
}
