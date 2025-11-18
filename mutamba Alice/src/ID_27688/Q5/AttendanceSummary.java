package ID_27688.Q5;

import java.util.Date;
import java.util.List;

public final class AttendanceSummary {
    private Date reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary() {
        this.reportDate = new Date();
    }

    public void generateSummary(List<AttendanceRecord> records) {
        totalPresent = 0;
        totalAbsent = 0;

        for(AttendanceRecord r : records) {
            if(r.getStatus().equals("Present")) totalPresent++;
            else totalAbsent++;
        }

        int totalSessions = totalPresent + totalAbsent;
        double attendancePercent = (totalPresent * 100.0) / totalSessions;

        System.out.println("Attendance Summary:");
        System.out.println("Total Present: " + totalPresent);
        System.out.println("Total Absent: " + totalAbsent);
        System.out.printf("Attendance Percentage: %.2f%%\n", attendancePercent);
    }
}
