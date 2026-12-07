import java.nio.file.Files;
import java.nio.file.Path;
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

public class WebServer {

    public static void main(String[] args) throws IOException {

        // Create a local web server
        HttpServer server = HttpServer.create(
            new InetSocketAddress("127.0.0.1", 8080), 0
        );

        // Create a test endpoint
        server.createContext("/health", exchange -> {

            String response = "CentsibleSpends backend is working!";

            byte[] bytes = response.getBytes(
                StandardCharsets.UTF_8
            );

            exchange.sendResponseHeaders(200, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.close();
        });

        // Start the server
        // Serve the onboarding website
server.createContext("/", exchange -> {

    String html = Files.readString(
        Path.of("website/index.html")
    );

    byte[] bytes = html.getBytes(
        StandardCharsets.UTF_8
    );

    exchange.getResponseHeaders().set(
        "Content-Type", "text/html; charset=UTF-8"
    );

    exchange.sendResponseHeaders(200, bytes.length);
    exchange.getResponseBody().write(bytes);
    exchange.close();
});
        server.start();

        System.out.println("CentsibleSpends server started!");
        System.out.println("http://localhost:8080/health");
    }
}