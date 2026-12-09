package smartcity.controller;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bson.Document;
import smartcity.model.User;
public class Req {
    public HttpExchange exchange;
    public String method;
    public String[] parts;
    public Map<String, String> query = new HashMap<>();
    public Document body = new Document();
    public String token = "";
    public User user = null;
    public Req(HttpExchange exchange) throws IOException {
        this.exchange = exchange;
        this.method = exchange.getRequestMethod();
        this.parts = exchange.getRequestURI().getPath().substring(1).split("/");
        String rawQuery = exchange.getRequestURI().getRawQuery();
        if (rawQuery != null) {
            for (String pair : rawQuery.split("&")) {
                String[] keyAndValue = pair.split("=", 2);
                String value = keyAndValue.length > 1 ? keyAndValue[1] : "";
                query.put(URLDecoder.decode(keyAndValue[0], StandardCharsets.UTF_8), URLDecoder.decode(value, StandardCharsets.UTF_8));
            }
        }
        String text = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8).trim();
        if (!text.isEmpty()) {
            try {
                body = Document.parse(text);
            } catch (Exception e) {
                body = new Document();
            }
        }
        String header = exchange.getRequestHeaders().getFirst("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            token = header.substring(7).trim();
            user = AuthController.findUser(token);
        }
    }
    public String param(String name) {
        String value = query.get(name);
        return value == null ? "" : value.trim();
    }
    public String text(String name) {
        Object value = body.get(name);
        return value == null ? "" : value.toString().trim();
    }
    public boolean needLogin() throws IOException {
        if (user == null) {
            message(401, "Please sign in first.");
            return false;
        }
        return true;
    }
    public boolean needAdmin() throws IOException {
        if (!needLogin()) {
            return false;
        }
        if (!user.isAdmin()) {
            message(403, "Only administrators can do this.");
            return false;
        }
        return true;
    }
    public void send(int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(status, bytes.length);
        OutputStream out = exchange.getResponseBody();
        out.write(bytes);
        out.close();
    }
    public void sendList(List<Document> list) throws IOException {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            json.append(i > 0 ? "," : "").append(list.get(i).toJson());
        }
        send(200, json.append("]").toString());
    }
    public void message(int status, String text) throws IOException {
        send(status, new Document("message", text).toJson());
    }
}
