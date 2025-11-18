package ID_27688.Q5;

public class Student {
    private String studentName;
    private String studentID;
    private int age;

    public Student(String studentName, String studentID, int age) {
        this.studentName = studentName;
        this.studentID = studentID;
        setAge(age);
    }

    public void setAge(int age) {
        if(age <= 0) throw new IllegalArgumentException("Age must be > 0");
        this.age = age;
    }

    // Getters
    public String getStudentName() { return studentName; }
    public String getStudentID() { return studentID; }
    public int getAge() { return age; }
}
