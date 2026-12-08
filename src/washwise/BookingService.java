
package washwise;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookingService {

    private List<Booking> bookings;
    private BookingFileHandler fileHandler;

    // Constructor
    public BookingService() {
        fileHandler = new BookingFileHandler();
        bookings = new ArrayList<>();
        bookings = fileHandler.loadBookings();
    }

    // Check whether a machine slot is available
    public boolean isSlotAvailable(String machine, String date, String timeSlot) {

        for (Booking booking : bookings) {

            if (booking.getMachine().equals(machine) &&
                booking.getDate().equals(date) &&
                booking.getTimeSlot().equals(timeSlot) &&
                booking.getStatus().equals("Booked")) {

                return false;
            }
        }

        return true;
    }

    // Generate a unique booking token
    private String generateToken() {

        String token;

        do {
            token = "WW" + UUID.randomUUID().toString().replace("-", "");
        } while (tokenExists(token));

        return token;
    }

    // Check whether token already exists
    private boolean tokenExists(String token) {

        for (Booking booking : bookings) {

            if (booking.getToken().equals(token)) {
                return true;
            }
        }

        return false;
    }

    // Create a new booking
    public boolean createBooking(String studentName, String roomNumber,
                                 String machine, String date, String timeSlot) {

        if (studentName == null || studentName.trim().isEmpty() ||
            roomNumber == null || roomNumber.trim().isEmpty() ||
            machine == null || machine.trim().isEmpty() ||
            date == null || date.trim().isEmpty() ||
            timeSlot == null || timeSlot.trim().isEmpty()) {

            return false;
        }

        studentName = studentName.trim();
        roomNumber = roomNumber.trim();

        if (!isSlotAvailable(machine, date, timeSlot)) {
            return false;
        }

        String token = generateToken();

        Booking booking = new Booking(
            studentName,
            roomNumber,
            machine,
            date,
            timeSlot,
            token,
            "Booked"
        );

        bookings.add(booking);

        fileHandler.saveBookings(bookings);

        return true;
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookings;
    }

    // Cancel a booking using its token
    public boolean cancelBooking(String token) {

        if (token == null || token.trim().isEmpty()) {
            return false;
        }

        for (Booking booking : bookings) {

            if (booking.getToken().equals(token) &&
                booking.getStatus().equals("Booked")) {

                booking.setStatus("Cancelled");

                fileHandler.saveBookings(bookings);

                return true;
            }
        }

        return false;
    }
}
