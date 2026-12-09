package smartcity.controller;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bson.Document;
import smartcity.dao.JobDao;
import smartcity.model.Job;
public class JobController {
    public static void handle(Req req) throws IOException {
        if (req.method.equals("GET")) {
            List<Document> answer = new ArrayList<>();
            for (Job job : JobDao.list(req.param("q"))) {
                answer.add(job.toDocument());
            }
            req.sendList(answer);
        } else if (req.method.equals("POST") && req.needAdmin()) {
            if (req.text("title").isEmpty() || req.text("employer").isEmpty() || req.text("field").isEmpty()) {
                req.message(400, "Title, employer and field are required.");
            } else {
                JobDao.add(new Job(UUID.randomUUID().toString(), req.text("title"), req.text("employer"), req.text("field"), req.text("closingDate")));
                req.message(201, "Added.");
            }
        } else if (req.method.equals("DELETE") && req.needAdmin() && req.parts.length > 2) {
            JobDao.delete(req.parts[2]);
            req.message(200, "Deleted.");
        }
    }
}
