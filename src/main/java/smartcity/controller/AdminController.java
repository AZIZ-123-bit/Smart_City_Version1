package smartcity.controller;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import smartcity.dao.UserDao;
import smartcity.model.User;
public class AdminController {
    public static void handle(Req req) throws Exception {
        if (!req.needAdmin()) {
            return;
        }
        if (req.method.equals("GET")) {
            List<Document> answer = new ArrayList<>();
            for (User u : UserDao.list()) {
                answer.add(u.toDocument());
            }
            req.sendList(answer);
        } else if (req.method.equals("DELETE") && req.parts.length > 2) {
            User target = UserDao.findById(req.parts[2]);
            if (target == null || target.isAdmin()) {
                req.message(400, "This user cannot be deleted.");
            } else {
                UserDao.delete(req.parts[2]);
                req.message(200, "Deleted.");
            }
        }
    }
}
