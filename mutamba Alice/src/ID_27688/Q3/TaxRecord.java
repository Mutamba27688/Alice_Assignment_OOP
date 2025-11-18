package ID_27688.Q3;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.math.RoundingMode;

public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     LocalDate assessmentDate, double assessedTax, double taxCredits,
                     LocalDate paymentDate, double paymentAmount,
                     String receiptNo) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code,
                tin, taxpayerName, address, employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax, taxCredits, paymentDate, paymentAmount);
        if (receiptNo == null || receiptNo.isBlank()) throw new TaxDataException("receiptNo required");
        this.receiptNo = receiptNo;
        this.totalTax = 0.0;
    }

    public String getReceiptNo() { return receiptNo; }
    public double getTotalTax() { return totalTax; }

    /**
     * computeTax() = (salary x rate) - credits
     * - salary comes from Employee (getSalary())
     * - rate comes from TaxCategory (getRate())
     * - credits comes from TaxAssessment (getTaxCredits())
     * Result must be >= 0 (if negative, return 0)
     */
    public double computeTax() {
        double salary = getSalary();
        double rate = getRate(); // e.g., 0.15 for 15%
        double credits = getTaxCredits();
        double raw = (salary * rate) - credits;
        double finalTax = raw < 0 ? 0.0 : raw;
        // round to 2 decimals
        BigDecimal bd = BigDecimal.valueOf(finalTax).setScale(2, RoundingMode.HALF_UP);
        totalTax = bd.doubleValue();
        return totalTax;
    }
}
