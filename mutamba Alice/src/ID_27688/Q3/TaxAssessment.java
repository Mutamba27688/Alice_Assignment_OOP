package ID_27688.Q3;

import java.time.LocalDate;

public class TaxAssessment extends TaxDeclaration {
    private LocalDate assessmentDate;
    private double assessedTax; // >= 0
    private double taxCredits;  // >= 0

    public TaxAssessment(int id, LocalDate createdDate, LocalDate updatedDate,
                         String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         LocalDate assessmentDate, double assessedTax, double taxCredits) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code,
                tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome);
        if (assessmentDate == null) throw new TaxDataException("assessmentDate required");
        if (assessedTax < 0) throw new TaxDataException("assessedTax must be >= 0");
        if (taxCredits < 0) throw new TaxDataException("taxCredits must be >= 0");
        this.assessmentDate = assessmentDate;
        this.assessedTax = assessedTax;
        this.taxCredits = taxCredits;
    }

    public LocalDate getAssessmentDate() { return assessmentDate; }
    public double getAssessedTax() { return assessedTax; }
    public double getTaxCredits() { return taxCredits; }
}

