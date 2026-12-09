package smartcity;
import java.io.FileInputStream;
import java.util.Properties;
public class Config {
    private static Properties settings = new Properties();
    static {
        try (FileInputStream file = new FileInputStream("config.properties")) {
            settings.load(file);
        } catch (Exception e) {
            System.out.println("config.properties not found, default settings are used.");
        }
    }
    public static String get(String name, String defaultValue) {
        String fromEnvironment = System.getenv(name.toUpperCase().replace('.', '_'));
        if (fromEnvironment != null && !fromEnvironment.isEmpty()) {
            return fromEnvironment.trim();
        }
        return settings.getProperty(name, defaultValue).trim();
    }
}
