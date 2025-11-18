package ID_27688.Q3;

import java.time.LocalDate;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate; // > 0
    private String code; // chars >= 3

    public TaxCategory(int id, LocalDate createdDate, LocalDate updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email);
        if (categoryName == null || categoryName.isBlank()) throw new TaxDataException("categoryName required");
        if (rate <= 0) throw new TaxDataException("rate must be > 0");
        if (code == null || code.trim().length() < 3) throw new TaxDataException("code must be at least 3 characters");
        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    public String getCategoryName() { return categoryName; }
    public double getRate() { return rate; }
    public String getCode() { return code; }
}

