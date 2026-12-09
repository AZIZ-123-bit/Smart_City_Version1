package smartcity.controller;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
public class Server {
    public static void start(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/api/", exchange -> api(exchange));
        server.createContext("/", exchange -> file(exchange));
        server.start();
    }
    private static void api(HttpExchange exchange) throws IOException {
        Req req = new Req(exchange);
        try {
            String section = req.parts.length > 1 ? req.parts[1] : "";
            if (section.equals("register") || section.equals("login") || section.equals("logout") || section.equals("me")) {
                AuthController.handle(req);
            } else if (section.equals("places")) {
                PlaceController.handle(req);
            } else if (section.equals("events") || section.equals("reservations")) {
                EventController.handle(req);
            } else if (section.equals("jobs")) {
                JobController.handle(req);
            } else if (section.equals("users")) {
                AdminController.handle(req);
            } else {
                req.message(404, "Unknown address.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.message(500, "Something went wrong on the server.");
        }
    }
    private static void file(HttpExchange exchange) throws IOException {
        String address = exchange.getRequestURI().getPath();
        if (address.equals("/")) {
            address = "/index.html";
        }
        Path file = Paths.get("web" + address);
        if (address.contains("..") || !Files.isRegularFile(file)) {
            exchange.sendResponseHeaders(404, -1);
            return;
        }
        String type = "text/plain; charset=utf-8";
        if (address.endsWith(".html")) type = "text/html; charset=utf-8";
        if (address.endsWith(".css")) type = "text/css; charset=utf-8";
        if (address.endsWith(".js")) type = "text/javascript; charset=utf-8";
        if (address.endsWith(".png")) type = "image/png";
        if (address.endsWith(".svg")) type = "image/svg+xml";
        byte[] bytes = Files.readAllBytes(file);
        exchange.getResponseHeaders().set("Content-Type", type);
        exchange.getResponseHeaders().set("Cache-Control", "no-cache");
        exchange.sendResponseHeaders(200, bytes.length);
        OutputStream out = exchange.getResponseBody();
        out.write(bytes);
        out.close();
    }
}
