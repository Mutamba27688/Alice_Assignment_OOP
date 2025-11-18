package ID_27688.Q1;

import java.time.LocalDate;

public class Sale extends Purchase {
    private LocalDate saleDate;
    private int soldQuantity; // >0
    private String customerName;

    public Sale(int id, LocalDate createdDate, LocalDate updatedDate,
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                LocalDate saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName);
        if (saleDate == null) throw new IllegalArgumentException("saleDate required");
        if (soldQuantity <= 0) throw new IllegalArgumentException("soldQuantity must be > 0");
        if (customerName == null || customerName.isEmpty()) throw new IllegalArgumentException("customerName required");

        // reduce stock (ensure enough)
        int current = getQuantityAvailable();
        if (soldQuantity > current) throw new IllegalArgumentException("not enough stock to sell");
        setQuantityAvailable(current - soldQuantity);

        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    public LocalDate getSaleDate() { return saleDate; }
    public int getSoldQuantity() { return soldQuantity; }
    public String getCustomerName() { return customerName; }
}
