package smartcity;
import smartcity.controller.Server;
import smartcity.dao.Database;
import smartcity.dao.SeedData;
public class Main {
    public static void main(String[] args) {
        int port = 8080;
        if (System.getenv("PORT") != null) {
            port = Integer.parseInt(System.getenv("PORT"));
        }
        try {
            System.out.println("Connecting to MongoDB and MySQL...");
            Database.getInstance();
            SeedData.run();
            Server.start(port);
            System.out.println("SmartCity is running! Open http://localhost:" + port);
        } catch (Exception e) {
            System.out.println("The program could not start. Are MongoDB and MySQL running? Is the password in config.properties correct?");
            System.out.println("Technical message: " + e.getMessage());
            System.exit(1);
        }
    }
}
