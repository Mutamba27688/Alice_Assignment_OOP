package ID_27688.Q5;

public class Instructor {
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(String instructorName, String email, String phone) {
        this.instructorName = instructorName;
        setEmail(email);
        setPhone(phone);
    }

    public void setEmail(String email) {
        if(!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$"))
            throw new IllegalArgumentException("Invalid email");
        this.email = email;
    }

    public void setPhone(String phone) {
        if(!phone.matches("\\d{10}"))
            throw new IllegalArgumentException("Phone must be 10 digits");
        this.phone = phone;
    }
}
