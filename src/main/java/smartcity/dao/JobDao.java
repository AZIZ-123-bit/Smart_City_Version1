package smartcity.dao;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import smartcity.model.Job;
public class JobDao {
    public static List<Job> list(String word) {
        List<Job> result = new ArrayList<>();
        List<Document> docs = Database.getInstance().jobs.find().sort(Sorts.ascending("closingDate")).into(new ArrayList<>());
        for (Document d : docs) {
            result.add(new Job(d.getString("_id"), d.getString("title"), d.getString("employer"), d.getString("field"), d.getString("closingDate")));
        }
        return Search.filter(result, word);
    }
    public static void add(Job job) {
        Database.getInstance().jobs.insertOne(job.toDocument());
    }
    public static void delete(String id) {
        Database.getInstance().jobs.deleteOne(Filters.eq("_id", id));
    }
}
