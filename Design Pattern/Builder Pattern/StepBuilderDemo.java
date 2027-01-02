
/*
    STEP BUILDER DESIGN PATTERN

    Example: URL Creation

    Required sequence:

    1. Protocol
    2. Host
    3. Optional properties
    4. Build

    Compiler galat sequence ko prevent karega.
*/


// PRODUCT CLASS

class URL {

    private final String protocol;
    private final String host;
    private final int port;

    private URL(Builder builder) {

        this.protocol = builder.protocol;
        this.host = builder.host;
        this.port = builder.port;
    }

    // STEP 1: Protocol interface

    interface ProtocolStep {

        // Protocol set karne ke baad
        // HostStep return hoga.

        HostStep protocol(String protocol);
    }

    // STEP 2: Host interface

    interface HostStep {

        // Host set karne ke baad
        // OptionalStep return hoga.

        OptionalStep host(String host);
    }

    // STEP 3: Optional properties interface

    interface OptionalStep {

        OptionalStep port(int port);

        // Final object create karne ka method

        URL build();
    }


    // ACTUAL BUILDER IMPLEMENTATION

    static class Builder implements
            ProtocolStep,
            HostStep,
            OptionalStep {

        private String protocol;
        private String host;
        private int port = -1;

        @Override
        public HostStep protocol(String protocol) {

            this.protocol = protocol;

            return this;
        }

        @Override
        public OptionalStep host(String host) {

            this.host = host;

            return this;
        }

        @Override
        public OptionalStep port(int port) {

            this.port = port;

            return this;
        }

        @Override
        public URL build() {

            return new URL(this);
        }
    }


    // Builder ka entry point

    public static ProtocolStep builder() {

        return new Builder();
    }


    public void display() {

        System.out.println(
            protocol + "://" + host +
            (port == -1 ? "" : ":" + port)
        );
    }
}


// MAIN CLASS

public class StepBuilderDemo {

    public static void main(String[] args) {

        URL url = URL.builder()

            // STEP 1
            .protocol("https")

            // STEP 2
            .host("google.com")

            // STEP 3
            .port(443)

            // FINAL STEP
            .build();

        url.display();


        // Ye code compile nahi hoga:

        // URL.builder().host("google.com");

        // Reason:
        // builder() ProtocolStep return karta hai.
        // ProtocolStep mein host() method available nahi hai.
    }
}
