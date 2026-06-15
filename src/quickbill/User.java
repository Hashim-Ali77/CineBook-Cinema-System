package quickbill;

/**
 * Encapsulated user authentication and session model class.
 */
public class User {
    private String username;
    private String password;
    private String activeBookingDetails; // Stores individual booking state data

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.activeBookingDetails = "No active bookings found."; // Default message for new users
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getActiveBookingDetails() {
        return activeBookingDetails;
    }

    public void setActiveBookingDetails(String activeBookingDetails) {
        this.activeBookingDetails = activeBookingDetails;
    }
}