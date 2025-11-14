import java.sql.*;
import java.util.Scanner;

public class FlightBookingSystem {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/flightdb";
        String user = "root";
        String pass = "M@nsi120";

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("✈ Connected to Flight Booking Database Successfully!");

            while (true) {
                System.out.println("\n=== FLIGHT BOOKING SYSTEM MENU ===");
                System.out.println("1. Add New Booking");
                System.out.println("2. View All Bookings");
                System.out.println("3. Update Booking Status");
                System.out.println("4. Delete Booking");
                System.out.println("5. Search Booking by ID");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> addBooking(con, sc);
                    case 2 -> viewBookings(con);
                    case 3 -> updateBooking(con, sc);
                    case 4 -> deleteBooking(con, sc);
                    case 5 -> searchBooking(con, sc);
                    case 6 -> {
                        System.out.println("Goodbye! ✈");
                        con.close();
                        sc.close();
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice! Try again.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ADD BOOKING
    public static void addBooking(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Flight Name: ");
        String flight = sc.nextLine();

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();

        System.out.print("Enter Seat Class (Economy/Business): ");
        String seatClass = sc.nextLine();

        System.out.print("Enter Status (Booked/Cancelled): ");
        String status = sc.nextLine();

        String query = "INSERT INTO flight_booking VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, flight);
            ps.setString(4, source);
            ps.setString(5, dest);
            ps.setString(6, seatClass);
            ps.setString(7, status);

            ps.executeUpdate();
            System.out.println("✔ Booking Added Successfully!");
        }
    }

    // VIEW ALL BOOKINGS
    public static void viewBookings(Connection con) throws SQLException {
        String query = "SELECT * FROM flight_booking";

        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(query)) {
            System.out.printf("%-5s %-15s %-15s %-10s %-12s %-10s %-10s%n",
                    "ID", "Passenger", "Flight", "Source", "Destination", "Class", "Status");
            System.out.println("--------------------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-15s %-15s %-10s %-12s %-10s %-10s%n",
                        rs.getInt("booking_id"),
                        rs.getString("passenger_name"),
                        rs.getString("flight_name"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("seat_class"),
                        rs.getString("status"));
            }
        }
    }

    // UPDATE BOOKING
    public static void updateBooking(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Booking ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Status (Booked/Cancelled): ");
        String status = sc.nextLine();

        String query = "UPDATE flight_booking SET status=? WHERE booking_id=?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✔ Booking Updated Successfully!");
            else
                System.out.println("❌ No Booking Found with ID " + id);
        }
    }

    // DELETE BOOKING
    public static void deleteBooking(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Booking ID to Delete: ");
        int id = sc.nextInt();

        String query = "DELETE FROM flight_booking WHERE booking_id=?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✔ Booking Deleted Successfully!");
            else
                System.out.println("❌ No Booking Found with ID " + id);
        }
    }

    // SEARCH BOOKING
    public static void searchBooking(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();

        String query = "SELECT * FROM flight_booking WHERE booking_id=?";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n📄 Booking Details:");
                System.out.println("ID: " + rs.getInt("booking_id"));
                System.out.println("Passenger: " + rs.getString("passenger_name"));
                System.out.println("Flight: " + rs.getString("flight_name"));
                System.out.println("Source: " + rs.getString("source"));
                System.out.println("Destination: " + rs.getString("destination"));
                System.out.println("Seat Class: " + rs.getString("seat_class"));
                System.out.println("Status: " + rs.getString("status"));
            } else {
                System.out.println("❌ No Booking Found with ID " + id);
            }
        }
    }
}
