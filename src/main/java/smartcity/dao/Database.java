package smartcity.dao;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import org.bson.Document;
import smartcity.Config;
public class Database {
    private static Database instance = null;
    public MongoCollection<Document> places;
    public MongoCollection<Document> jobs;
    private String sqlUrl = Config.get("sql.url", "jdbc:mysql://localhost:3306/smartcity?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true");
    private String sqlUser = Config.get("sql.user", "root");
    private String sqlPassword = Config.get("sql.password", "");
    private Database() throws SQLException {
        MongoClient client = MongoClients.create(Config.get("mongo.url", "mongodb://localhost:27017/?serverSelectionTimeoutMS=4000"));
        MongoDatabase database = client.getDatabase("smartcity_app");
        places = database.getCollection("places");
        jobs = database.getCollection("jobs");
        places.countDocuments();
        createTables();
    }
    public static Database getInstance() {
        if (instance == null) {
            try {
                instance = new Database();
            } catch (SQLException e) {
                throw new RuntimeException("MySQL problem: " + e.getMessage(), e);
            }
        }
        return instance;
    }
    public Connection sql() throws SQLException {
        return DriverManager.getConnection(sqlUrl, sqlUser, sqlPassword);
    }
    private void createTables() throws SQLException {
        try (Connection c = sql(); Statement s = c.createStatement()) {
            s.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id VARCHAR(36) PRIMARY KEY, full_name VARCHAR(100) NOT NULL, email VARCHAR(150) NOT NULL UNIQUE, " +
                    "salt VARCHAR(36) NOT NULL, password_hash VARCHAR(64) NOT NULL, role VARCHAR(10) NOT NULL)");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS events (" +
                    "id VARCHAR(36) PRIMARY KEY, title VARCHAR(150) NOT NULL, sport VARCHAR(60) NOT NULL, venue VARCHAR(100) NOT NULL, " +
                    "event_date VARCHAR(20) NOT NULL, capacity INT NOT NULL, reserved INT NOT NULL DEFAULT 0, " +
                    "CHECK (reserved >= 0 AND reserved <= capacity))");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS reservations (" +
                    "id VARCHAR(36) PRIMARY KEY, user_id VARCHAR(36) NOT NULL, event_id VARCHAR(36) NOT NULL, " +
                    "quantity INT NOT NULL, status VARCHAR(12) NOT NULL, code VARCHAR(20) NOT NULL, " +
                    "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE, " +
                    "FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE)");
        }
    }
}
