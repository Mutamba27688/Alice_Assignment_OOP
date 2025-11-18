package ID_27688.Q3;

import java.time.LocalDate;

public class Employee extends Employer {
    private String employeeName;
    private double salary; // > 0
    private String employeeTIN; // valid TIN

    public Employee(int id, LocalDate createdDate, LocalDate updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact);
        if (employeeName == null || employeeName.isBlank()) throw new TaxDataException("employeeName required");
        if (salary <= 0) throw new TaxDataException("salary must be > 0");
        if (employeeTIN == null || !employeeTIN.matches("\\d{9}")) throw new TaxDataException("employeeTIN must be 9 digits");
        this.employeeName = employeeName;
        this.salary = salary;
        this.employeeTIN = employeeTIN;
    }

    public String getEmployeeName() { return employeeName; }
    public double getSalary() { return salary; }
    public String getEmployeeTIN() { return employeeTIN; }
}

