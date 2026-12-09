package smartcity.model;
import org.bson.Document;
public class Job implements Searchable {
    private String id;
    private String title;
    private String employer;
    private String field;
    private String closingDate;
    public Job(String id, String title, String employer, String field, String closingDate) {
        this.id = id;
        this.title = title;
        this.employer = employer;
        this.field = field;
        this.closingDate = closingDate;
    }
    public boolean matches(String word) {
        String text = (title + " " + employer + " " + field).toLowerCase();
        return text.contains(word.toLowerCase());
    }
    public Document toDocument() {
        Document doc = new Document();
        doc.append("_id", id).append("title", title).append("employer", employer);
        doc.append("field", field).append("closingDate", closingDate);
        return doc;
    }
}
