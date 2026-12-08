package washwise;

public class Booking {

    private String studentName;
    private String roomNumber;
    private String machine;
    private String date;
    private String timeSlot;
    private String token;
    private String status;

    public Booking(String studentName, String roomNumber,
            String machine, String date,
            String timeSlot, String token, String status) {

        this.studentName = studentName;
        this.roomNumber = roomNumber;
        this.machine = machine;
        this.date = date;
        this.timeSlot = timeSlot;
        this.token = token;
        this.status = status;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getMachine() {
        return machine;
    }

    public void setMachine(String machine) {
        this.machine = machine;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
