package ID_27688.Q1;

import java.time.LocalDate;

public class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone; // 10 digits

    public Supplier(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        if (supplierName == null || supplierName.isEmpty()) throw new IllegalArgumentException("supplierName required");
        if (supplierEmail == null || !supplierEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new IllegalArgumentException("invalid email");
        if (supplierPhone == null || !supplierPhone.matches("\\d{10}")) throw new IllegalArgumentException("supplierPhone must be 10 digits");
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.supplierPhone = supplierPhone;
    }

    public String getSupplierName() { return supplierName; }
    public String getSupplierEmail() { return supplierEmail; }
    public String getSupplierPhone() { return supplierPhone; }
}
