package ID_27688.Q6;

public class Employee extends Department {
    private int employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                    java.util.Date createdDate, java.util.Date updatedDate,
                    String deptName, String deptCode, String managerName,
                    int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, orgName, orgCode, rssbNumber, contactEmail, createdDate, updatedDate, deptName, deptCode, managerName);
        setEmployeeID(employeeID);
        setFullName(fullName);
        setPosition(position);
        setBaseSalary(baseSalary);
        this.rssbRegistered = rssbRegistered;
    }

    public void setEmployeeID(int employeeID) {
        if(employeeID < 1000) throw new IllegalArgumentException("Employee ID must be >= 1000");
        this.employeeID = employeeID;
    }

    public void setFullName(String fullName) {
        if(fullName == null || fullName.isEmpty()) throw new IllegalArgumentException("Full name cannot be empty");
        this.fullName = fullName;
    }

    public void setPosition(String position) {
        if(position == null || position.isEmpty()) throw new IllegalArgumentException("Position cannot be empty");
        this.position = position;
    }

    public void setBaseSalary(double baseSalary) {
        if(baseSalary <= 0) throw new IllegalArgumentException("Base salary must be > 0");
        this.baseSalary = baseSalary;
    }

    // Getters
    public int getEmployeeID() { return employeeID; }
    public String getFullName() { return fullName; }
    public String getPosition() { return position; }
    public double getBaseSalary() { return baseSalary; }
    public boolean isRssbRegistered() { return rssbRegistered; }
}
