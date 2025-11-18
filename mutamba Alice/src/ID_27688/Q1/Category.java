package ID_27688.Q1;

import java.time.LocalDate;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode; // alphanumeric >= 3 chars

    public Category(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        if (categoryName == null || categoryName.length() < 1) throw new IllegalArgumentException("categoryName required");
        if (categoryCode == null || !categoryCode.matches("[A-Za-z0-9]{3,}")) throw new IllegalArgumentException("categoryCode must be alphanumeric and >=3 chars");
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() { return categoryName; }
    public String getCategoryCode() { return categoryCode; }
}
