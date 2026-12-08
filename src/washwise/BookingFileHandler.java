
package washwise;

import java.io.*; // File reading and writing
import java.nio.file.*; // Working with file paths and files
import java.util.ArrayList; // Storing multiple bookings
import java.util.List; // Working with a collection of bookings

public class BookingFileHandler {

    private static final String FILE_PATH = "data/bookings.csv";
    // FILE_PATH tells Java where our booking data should be stored.

    public void saveBookings(List<Booking> bookings) {
        try {
            File file = new File(FILE_PATH);
            file.getParentFile().mkdirs();

            BufferedWriter writer = new BufferedWriter(new FileWriter(file));

            writer.write("StudentName,RoomNumber,Machine,Date,TimeSlot,Token,Status");
            writer.newLine();
            for (Booking booking : bookings) {
                writer.write(
                        booking.getStudentName() + "," +
                                booking.getRoomNumber() + "," +
                                booking.getMachine() + "," +
                                booking.getDate() + "," +
                                booking.getTimeSlot() + "," +
                                booking.getToken() + "," +
                                booking.getStatus());
                writer.newLine();
            }

            writer.close();
            System.out.println("Bookings saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    public List<Booking> loadBookings() {

        List<Booking> bookings = new ArrayList<>();

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return bookings;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            // Skip the first line (CSV header)
            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 7) {

                    Booking booking = new Booking(
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            data[5],
                            data[6]);

                    bookings.add(booking);
                }
            }

        } catch (IOException e) {

            System.out.println("Error loading bookings: " + e.getMessage());

        }

        return bookings;
    }
}

