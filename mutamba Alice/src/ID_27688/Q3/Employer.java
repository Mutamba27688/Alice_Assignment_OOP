package ID_27688.Q3;

import java.time.LocalDate;

public class Employer extends Taxpayer {
    private String employerName;
    private String employerTIN; // 9 digits
    private String contact; // 10 digit phone

    public Employer(int id, LocalDate createdDate, LocalDate updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address);
        if (employerName == null || employerName.isBlank()) throw new TaxDataException("employerName required");
        if (employerTIN == null || !employerTIN.matches("\\d{9}")) throw new TaxDataException("employerTIN must be 9 digits");
        if (contact == null || !contact.matches("\\d{10}")) throw new TaxDataException("contact must be 10 digits");
        this.employerName = employerName;
        this.employerTIN = employerTIN;
        this.contact = contact;
    }

    public String getEmployerName() { return employerName; }
    public String getEmployerTIN() { return employerTIN; }
    public String getContact() { return contact; }
}

