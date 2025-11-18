package ID_27688.Q5;

public class Course {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(String courseName, String courseCode, int credits) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        setCredits(credits);
    }

    public void setCredits(int credits) {
        if(credits <= 0) throw new IllegalArgumentException("Credits must be > 0");
        this.credits = credits;
    }
}
