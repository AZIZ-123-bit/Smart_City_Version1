package smartcity.controller;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.sql.SQLException;
import org.bson.Document;
import smartcity.dao.UserDao;
import smartcity.model.User;
public class AuthController {
    private static Map<String, String> sessions = new HashMap<>();
    public static User findUser(String token) {
        String userId = sessions.get(token);
        if (userId == null) {
            return null;
        }
        try {
            return UserDao.findById(userId);
        } catch (SQLException e) {
            return null;
        }
    }
    public static void handle(Req req) throws Exception {
        String action = req.parts[1];
        if (action.equals("register")) {
            register(req);
        } else if (action.equals("login")) {
            login(req);
        } else if (action.equals("logout")) {
            sessions.remove(req.token);
            req.message(200, "Signed out.");
        } else if (req.user == null) {
            req.send(200, "{\"user\": null}");
        } else {
            req.send(200, new Document("user", req.user.toDocument()).toJson());
        }
    }
    private static void register(Req req) throws Exception {
        String name = req.text("fullName");
        String email = req.text("email").toLowerCase();
        String password = req.text("password");
        if (name.length() < 2 || name.length() > 100) {
            req.message(400, "Please enter your full name.");
        } else if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            req.message(400, "Please enter a valid e-mail address.");
        } else if (password.length() < 8 || !password.matches(".*[A-Za-z].*") || !password.matches(".*[0-9].*")) {
            req.message(400, "The password needs at least 8 characters, with a letter and a digit.");
        } else if (UserDao.findByEmail(email) != null) {
            req.message(409, "An account with this e-mail already exists.");
        } else {
            User user = User.create(name, email, password, "USER");
            UserDao.add(user);
            req.send(201, user.toDocument().toJson());
        }
    }
    private static void login(Req req) throws Exception {
        User user = UserDao.findByEmail(req.text("email").toLowerCase());
        if (user == null || !user.passwordIs(req.text("password"))) {
            req.message(401, "E-mail or password is not correct.");
            return;
        }
        String token = UUID.randomUUID().toString() + UUID.randomUUID();
        sessions.put(token, user.getId());
        Document answer = new Document("token", token).append("user", user.toDocument());
        req.send(200, answer.toJson());
    }
}
