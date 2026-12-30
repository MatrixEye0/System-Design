
public class FactoryMethod {

    // =====================================================
    // 1. PRODUCT INTERFACE
    // =====================================================

    interface Transport {

        void deliver();
    }


    // =====================================================
    // 2. CONCRETE PRODUCTS
    // =====================================================

    static class Truck implements Transport {

        @Override
        public void deliver() {

            System.out.println("Delivery using Truck");
        }
    }


    static class Ship implements Transport {

        @Override
        public void deliver() {

            System.out.println("Delivery using Ship");
        }
    }


    static class Airplane implements Transport {

        @Override
        public void deliver() {

            System.out.println("Delivery using Airplane");
        }
    }


    // =====================================================
    // 3. ABSTRACT CREATOR
    // =====================================================

    abstract static class Logistics {

        // Factory Method:
        // Subclasses decide karengi kaunsa Transport create hoga.

        abstract Transport createTransport();


        // Common business logic.
        // Is method ko subclasses reuse kar sakti hain.

        public void planDelivery() {

            Transport transport = createTransport();

            transport.deliver();
        }
    }


    // =====================================================
    // 4. CONCRETE CREATORS
    // =====================================================

    static class RoadLogistics extends Logistics {

        @Override
        Transport createTransport() {

            return new Truck();
        }
    }


    static class SeaLogistics extends Logistics {

        @Override
        Transport createTransport() {

            return new Ship();
        }
    }


    static class AirLogistics extends Logistics {

        @Override
        Transport createTransport() {

            return new Airplane();
        }
    }


    // =====================================================
    // 5. MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        // Road Logistics
        Logistics road = new RoadLogistics();

        road.planDelivery();


        // Sea Logistics
        Logistics sea = new SeaLogistics();

        sea.planDelivery();


        // Air Logistics
        Logistics air = new AirLogistics();

        air.planDelivery();
    }
}
