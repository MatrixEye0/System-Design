
/*
    DECORATOR + BUILDER PATTERN

    Example: URL Builder

    Basic Builder:
    URL create karega.

    Logging Decorator:
    URL creation ki logging karega.

    Security Decorator:
    URL validate karega.

    Original Builder ko modify nahi karna padega.
*/


// PRODUCT CLASS

class URL {

    private final String url;

    URL(String url) {
        this.url = url;
    }

    public String toString() {
        return url;
    }
}


// BUILDER INTERFACE

interface URLBuilder {

    URL build();
}


// BASIC BUILDER

class BasicURLBuilder implements URLBuilder {

    private String protocol;
    private String host;

    BasicURLBuilder(String protocol, String host) {

        this.protocol = protocol;
        this.host = host;
    }

    @Override
    public URL build() {

        // Actual URL creation

        String result = protocol + "://" + host;

        return new URL(result);
    }
}


// DECORATOR 1: LOGGING

class LoggingDecorator implements URLBuilder {

    // Original Builder ka reference

    private URLBuilder builder;

    LoggingDecorator(URLBuilder builder) {

        this.builder = builder;
    }

    @Override
    public URL build() {

        // Additional behavior before build

        System.out.println("Starting URL creation...");

        // Original Builder ka method call

        URL url = builder.build();

        // Additional behavior after build

        System.out.println("URL created successfully!");

        return url;
    }
}


// DECORATOR 2: SECURITY

class SecurityDecorator implements URLBuilder {

    private URLBuilder builder;

    SecurityDecorator(URLBuilder builder) {

        this.builder = builder;
    }

    @Override
    public URL build() {

        // Security check before object creation

        System.out.println("Checking URL security...");

        // Original Builder ka build call

        URL url = builder.build();

        // Final security validation

        if (!url.toString().startsWith("https://")) {

            throw new SecurityException(
                "Only HTTPS URLs are allowed"
            );
        }

        return url;
    }
}


// MAIN CLASS

public class DecoratorBuilderDemo {

    public static void main(String[] args) {

        // STEP 1: Basic Builder

        URLBuilder basic = new BasicURLBuilder(
            "https",
            "google.com"
        );

        // STEP 2: Logging Decorator
        // Basic Builder ke around logging add ki.

        URLBuilder logging =
            new LoggingDecorator(basic);

        // STEP 3: Security Decorator
        // Logging Decorator ke around security add ki.

        URLBuilder security =
            new SecurityDecorator(logging);

        // STEP 4: Build

        URL url = security.build();

        System.out.println(url);
    }
}
