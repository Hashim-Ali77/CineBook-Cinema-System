package quickbill;

import java.util.ArrayList;

/**
 * Backend Data Broker Engine handling mock data storage, pricing logic sets,
 * and cross-room showtime scheduling validation rules.
 */
public class DatabaseMock {
    private static ArrayList<User> userTable = new ArrayList<>();
    private static User currentUserSession = null; // Tracks who is currently logged in

    static {
        // Mock profile initialized for fast viva testing
        userTable.add(new User("admin", "password123"));
    }

    public static String[] getMovies() {
        return new String[]{
            "The Shawshank Redemption", "The Godfather", "The Dark Knight",
            "Pulp Fiction", "Inception", "The Matrix", "Forrest Gump",
            "Fight Club", "Interstellar", "The Lord of the Rings: The Fellowship of the Ring"
        };
    }

    public static String[] getRooms() {
        return new String[]{"1A", "2D", "3F", "4E", "5J", "7U", "9Z"};
    }

    public static String[] getSeatTypes() {
        return new String[]{"Regular (+Rs. 0)", "Super Regular (+Rs. 200)", "Comfort (+Rs. 300)", "Ultra Comfort (+Rs. 500)"};
    }

    public static String[] getShowtimes() {
        return new String[]{"12:00 PM", "03:00 PM", "06:00 PM", "09:00 PM", "12:00 AM"};
    }

    public static User getCurrentUserSession() {
        return currentUserSession;
    }

    public static void setCurrentUserSession(User user) {
        currentUserSession = user;
    }

    public static void registerUser(String username, String password) throws Exception {
        if (username.isEmpty() || password.isEmpty()) {
            throw new IllegalArgumentException("Fields cannot be empty!");
        }
        for (User u : userTable) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                throw new Exception("Username already exists!");
            }
        }
        userTable.add(new User(username, password));
    }

    public static boolean loginUser(String username, String password) throws Exception {
        if (username.isEmpty() || password.isEmpty()) {
            throw new IllegalArgumentException("Fields cannot be empty!");
        }
        for (User u : userTable) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                currentUserSession = u; // Set active session tracker
                return true;
            }
        }
        return false;
    }

    public static int calculateTicketPrice(String seatType) {
        int basePrice = 800;
        if (seatType == null) return basePrice;
        if (seatType.contains("Ultra Comfort")) return basePrice + 500;
        if (seatType.contains("Comfort")) return basePrice + 300;
        if (seatType.contains("Super Regular")) return basePrice + 200;
        return basePrice;
    }

    public static void processBooking(String name, String movie, String room, String seatType, String dateStr, String timeStr) throws Exception {
        if (name.trim().isEmpty()) {
            throw new Exception("Booking Error: Guest Name field cannot be blank!");
        }
        if (dateStr == null || dateStr.trim().isEmpty()) {
            throw new Exception("Booking Error: Please pick a valid show date via the calendar.");
        }

        // Room allocation clash validation checking rule
        if (room.equals("1A") && timeStr.equals("03:00 PM")) {
            throw new Exception("Scheduling Conflict: Room " + room + " is already reserved for a 3-hour show block during " + timeStr);
        }

        // Update active user session record directly upon successful processing
        if (currentUserSession != null) {
            String details = "<html><b>Active Booking Details:</b><br>" +
                             "Guest: " + name + "<br>" +
                             "Movie: " + movie + "<br>" +
                             "Theatre Room: " + room + "<br>" +
                             "Seat: " + seatType + "<br>" +
                             "Date: " + dateStr + " | Time: " + timeStr + "<br>" +
                             "Total Paid: Rs. " + calculateTicketPrice(seatType) + "</html>";
            currentUserSession.setActiveBookingDetails(details);
        }
    }
}