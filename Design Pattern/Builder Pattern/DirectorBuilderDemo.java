
/*
    BUILDER DESIGN PATTERN WITH DIRECTOR

    Example: URL Creation

    Product  = URL
    Builder  = URLBuilder Interface
    Concrete Builder = ConcreteURLBuilder
    Director = URLDirector
    Client   = Main Method

    Director decide karega URL kaise create hoga.
*/


// STEP 1: PRODUCT CLASS

class URL {

    private String protocol;
    private String host;
    private int port;
    private String path;
    private String query;

    // Constructor

    URL(String protocol, String host,
        int port, String path, String query) {

        this.protocol = protocol;
        this.host = host;
        this.port = port;
        this.path = path;
        this.query = query;
    }

    // URL display

    public void display() {

        StringBuilder url = new StringBuilder();

        url.append(protocol)
           .append("://")
           .append(host);

        if (port != -1) {
            url.append(":").append(port);
        }

        if (!path.isEmpty()) {
            url.append("/").append(path);
        }

        if (!query.isEmpty()) {
            url.append("?").append(query);
        }

        System.out.println(url);
    }
}


// STEP 2: BUILDER INTERFACE

interface URLBuilder {

    // Different URL components set karne ke methods

    void setProtocol(String protocol);

    void setHost(String host);

    void setPort(int port);

    void setPath(String path);

    void setQuery(String query);

    // Final URL object return karega

    URL build();
}


// STEP 3: CONCRETE BUILDER

class ConcreteURLBuilder implements URLBuilder {

    private String protocol;
    private String host;
    private int port;
    private String path;
    private String query;

    // Har new build ke liye default values reset

    public ConcreteURLBuilder() {
        reset();
    }

    private void reset() {

        protocol = "https";
        host = "";
        port = -1;
        path = "";
        query = "";
    }

    @Override
    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    @Override
    public void setHost(String host) {
        this.host = host;
    }

    @Override
    public void setPort(int port) {
        this.port = port;
    }

    @Override
    public void setPath(String path) {
        this.path = path;
    }

    @Override
    public void setQuery(String query) {
        this.query = query;
    }

    @Override
    public URL build() {

        // Current values se final Product create

        URL url = new URL(
            protocol,
            host,
            port,
            path,
            query
        );

        // Builder ko next creation ke liye reset kar do

        reset();

        return url;
    }
}


// STEP 4: DIRECTOR CLASS

class URLDirector {

    // Google Search URL banane ka predefined process

    public void createGoogleSearch(URLBuilder builder) {

        builder.setProtocol("https");

        builder.setHost("google.com");

        builder.setPath("search");

        builder.setQuery("q=java");

        // Optional port set nahi kiya
    }

    // YouTube URL banane ka predefined process

    public void createYouTubeURL(URLBuilder builder) {

        builder.setProtocol("https");

        builder.setHost("youtube.com");

        builder.setPath("watch");

        builder.setQuery("v=12345");

    }
}


// STEP 5: CLIENT / MAIN CLASS

public class DirectorBuilderDemo {

    public static void main(String[] args) {

        // Builder object create

        URLBuilder builder = new ConcreteURLBuilder();

        // Director object create

        URLDirector director = new URLDirector();


        // Google URL creation

        director.createGoogleSearch(builder);

        URL googleURL = builder.build();

        System.out.println("Google URL:");

        googleURL.display();


        // YouTube URL creation

        director.createYouTubeURL(builder);

        URL youtubeURL = builder.build();

        System.out.println("YouTube URL:");

        youtubeURL.display();
    }
}
