package ID_27688.Q5;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Add Students
        List<Student> students = new ArrayList<>();
        System.out.println("Enter number of students:");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline
        for(int i = 0; i < n; i++) {
            System.out.println("Student Name:");
            String name = sc.nextLine();
            System.out.println("Student ID:");
            String id = sc.nextLine();
            System.out.println("Age:");
            int age = sc.nextInt();
            sc.nextLine();
            students.add(new Student(name, id, age));
        }

        // Create a class session
        ClassSession session = new ClassSession(new Date(), "Introduction to OOP");

        // Record Attendance
        List<AttendanceRecord> records = new ArrayList<>();
        for(Student s : students) {
            System.out.println("Is " + s.getStudentName() + " present? (Present/Absent)");
            String status = sc.nextLine();
            records.add(new AttendanceRecord(s.getStudentID(), "S1", status));
        }

        // Generate Attendance Summary
        AttendanceSummary summary = new AttendanceSummary();
        summary.generateSummary(records);

        sc.close();
    }
}
