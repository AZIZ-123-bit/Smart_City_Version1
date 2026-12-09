package smartcity.dao;
import java.sql.SQLException;
import java.time.LocalDate;
import smartcity.model.*;
public class SeedData {
    private static int counter = 0;
    private static String id() {
        counter = counter + 1;
        return "s" + counter;
    }
    private static String day(int days) {
        return LocalDate.now().plusDays(days) + " 15:00";
    }
    public static void run() throws SQLException {
        if (UserDao.count() == 0) {
            UserDao.add(User.create("Admin", "admin@city.com", "admin123", "ADMIN"));
            UserDao.add(User.create("User", "user@city.com", "user123", "USER"));
        }
        if (Database.getInstance().places.countDocuments() == 0) {
            seedPlaces();
            seedJobs();
        }
        if (EventDao.count() == 0) {
            seedEvents();
        }
    }
    private static void seedPlaces() {
        PlaceDao.add(new Hotel(id(), "Bay View Hotel", "Comfortable hotel near the waterfront with free breakfast.", "12 Harbour Road", "from 85 pounds per night"));
        PlaceDao.add(new Hotel(id(), "Castle Gate Inn", "Small friendly inn opposite the old castle.", "3 Castle Street", "from 70 pounds per night"));
        PlaceDao.add(new Hotel(id(), "Student Stay Hostel", "Cheap beds for students and backpackers.", "45 Park Lane", "from 25 pounds per night"));
        PlaceDao.add(new Restaurant(id(), "The Welsh Table", "Traditional Welsh dishes, lamb and cawl.", "8 Market Street", "Welsh"));
        PlaceDao.add(new Restaurant(id(), "Napoli Corner", "Pizza and pasta cooked in a wood oven.", "21 High Street", "Italian"));
        PlaceDao.add(new Restaurant(id(), "Spice Garden", "Curries and vegetarian dishes.", "5 Station Road", "Indian"));
        PlaceDao.add(new Attraction(id(), "City Castle", "Old castle with a tower and a museum inside.", "Castle Square", "9:00 to 17:00"));
        PlaceDao.add(new Attraction(id(), "Riverside Park", "Large free park with a river and cycle paths.", "River Walk", "All day"));
        PlaceDao.add(new Attraction(id(), "National Museum", "Art, nature and history of the region.", "Museum Avenue", "10:00 to 17:00"));
        PlaceDao.add(new University(id(), "Cardiff Metropolitan University", "University with many programmes, including software engineering.", "Llandaff Campus, Cardiff", "BSc, MSc, PhD"));
        PlaceDao.add(new University(id(), "Bay City University", "Large university with science and art faculties.", "5 University Avenue", "BA, BSc, MA"));
        PlaceDao.add(new School(id(), "Harbour College", "College with technical and business courses.", "30 Dock Street", "College"));
        PlaceDao.add(new School(id(), "Oak Hill School", "Secondary school with a sixth form.", "2 Oak Hill", "Secondary school"));
        PlaceDao.add(new Library(id(), "Central Library", "Big public library with study rooms and free Wi-Fi.", "The Hayes", "9:00 to 20:00"));
        PlaceDao.add(new Library(id(), "Campus Library", "Quiet library for students, open late during exams.", "Llandaff Campus", "8:00 to 22:00"));
        PlaceDao.add(new Business(id(), "City Business Centre", "Offices, meeting rooms and a start-up space.", "1 Enterprise Way", "Services"));
        PlaceDao.add(new Business(id(), "Harbour Tech Park", "Software and digital companies.", "10 Dock Street", "Technology"));
        PlaceDao.add(new Business(id(), "Green Energy Hub", "Companies working on solar and wind energy.", "22 Power Road", "Energy"));
    }
    private static void seedEvents() throws SQLException {
        EventDao.add(new SportEvent(id(), "City FC vs Harbour United", "Football", "City Stadium", day(4), 150, 0));
        EventDao.add(new SportEvent(id(), "Wales Rugby Cup Final", "Rugby", "National Arena", day(9), 200, 0));
        EventDao.add(new SportEvent(id(), "Basketball: Dragons vs Stars", "Basketball", "Sports Hall", day(6), 80, 0));
        EventDao.add(new SportEvent(id(), "City 10K Run", "Athletics", "Riverside Park", day(14), 300, 0));
        EventDao.add(new SportEvent(id(), "Tennis Open Day", "Tennis", "Park Tennis Club", day(11), 60, 0));
        EventDao.add(new SportEvent(id(), "Swimming Championship", "Swimming", "Aqua Centre", day(18), 100, 0));
    }
    private static void seedJobs() {
        JobDao.add(new Job(id(), "Junior Java Developer", "Harbour Tech Park", "Technology", LocalDate.now().plusDays(20).toString()));
        JobDao.add(new Job(id(), "Web Designer", "City Business Centre", "Technology", LocalDate.now().plusDays(25).toString()));
        JobDao.add(new Job(id(), "Student Library Assistant", "Campus Library", "Education", LocalDate.now().plusDays(12).toString()));
        JobDao.add(new Job(id(), "Restaurant Waiter", "Napoli Corner", "Hospitality", LocalDate.now().plusDays(10).toString()));
        JobDao.add(new Job(id(), "Solar Panel Technician", "Green Energy Hub", "Energy", LocalDate.now().plusDays(30).toString()));
        JobDao.add(new Job(id(), "Museum Guide", "National Museum", "Tourism", LocalDate.now().plusDays(15).toString()));
    }
}
