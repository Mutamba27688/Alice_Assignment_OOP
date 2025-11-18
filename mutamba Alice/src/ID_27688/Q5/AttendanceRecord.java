package ID_27688.Q5;

public class AttendanceRecord {
    private String studentID;
    private String sessionID;
    private String status;

    public AttendanceRecord(String studentID, String sessionID, String status) {
        this.studentID = studentID;
        this.sessionID = sessionID;
        setStatus(status);
    }

    public void setStatus(String status) {
        if(!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent"))
            throw new IllegalArgumentException("Status must be Present/Absent");

        // Store in proper case
        this.status = status.substring(0,1).toUpperCase() + status.substring(1).toLowerCase();
    }

    // Getters
    public String getStatus() { return status; }
    public String getStudentID() { return studentID; }
    public String getSessionID() { return sessionID; }
}
