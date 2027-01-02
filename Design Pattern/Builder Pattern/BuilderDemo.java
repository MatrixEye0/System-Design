
/*
    NORMAL BUILDER DESIGN PATTERN

    Example: URL Builder

    Mandatory:
    1. Protocol
    2. Host

    Optional:
    1. Port
    2. Path
    3. Query
*/

// PRODUCT CLASS
class URL {

    private final String protocol;
    private final String host;
    private final int port;
    private final String path;
    private final String query;

    // Private constructor
    // Direct object creation ko restrict kar diya.
    // Builder hi URL object create karega.

    private URL(Builder builder) {

        this.protocol = builder.protocol;
        this.host = builder.host;
        this.port = builder.port;
        this.path = builder.path;
        this.query = builder.query;
    }

    // BUILDER CLASS

    static class Builder {

        // Mandatory properties
        private String protocol;
        private String host;

        // Optional properties
        private int port = -1;
        private String path = "";
        private String query = "";

        // Mandatory values constructor se set hongi.

        Builder(String protocol, String host) {

            this.protocol = protocol;
            this.host = host;
        }

        // Optional port set karna

        public Builder port(int port) {

            this.port = port;

            // Current Builder object return
            // Isse method chaining possible hoti hai.

            return this;
        }

        // Optional path set karna

        public Builder path(String path) {

            this.path = path;

            return this;
        }

        // Optional query set karna

        public Builder query(String query) {

            this.query = query;

            return this;
        }

        // Final URL object create karna

        public URL build() {

            if (protocol == null || host == null) {
                throw new IllegalStateException(
                    "Protocol and Host required"
                );
            }

            return new URL(this);
        }
    }

    // URL display karna

    public void display() {

        StringBuilder result = new StringBuilder();

        result.append(protocol)
              .append("://")
              .append(host);

        if (port != -1) {
            result.append(":").append(port);
        }

        if (!path.isEmpty()) {
            result.append("/")
                  .append(path);
        }

        if (!query.isEmpty()) {
            result.append("?")
                  .append(query);
        }

        System.out.println(result);
    }
}


// MAIN CLASS

public class BuilderDemo {

    public static void main(String[] args) {

        // Step-by-step URL creation

        URL url = new URL.Builder(
            "https",
            "google.com"
        )

        .port(443)
        .path("search")
        .query("q=java")

        .build();

        url.display();
    }
}
