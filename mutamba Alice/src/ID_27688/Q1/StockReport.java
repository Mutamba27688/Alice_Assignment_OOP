package ID_27688.Q1;

import java.time.LocalDate;
import java.util.List;

public final class StockReport extends Inventory {
    private LocalDate reportDate;
    private String remarks;

    public StockReport(int id, LocalDate createdDate, LocalDate updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                       LocalDate saleDate, int soldQuantity, String customerName,
                       LocalDate reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName);
        if (reportDate == null) throw new IllegalArgumentException("reportDate required");
        this.reportDate = reportDate;
        this.remarks = remarks == null ? "" : remarks;
    }

    public LocalDate getReportDate() { return reportDate; }
    public String getRemarks() { return remarks; }

    // Required: generates a summary of total stock and sales
    public void generateReport(List<StockItem> items, int totalSold) {
        // recompute stock value with provided items
        for (StockItem it : items) {
            addItem(it);
        }
        computeStockValue();
        int totalQty = totalItemsCount();
        double totalValue = getStockValue();

        // Print report; per Output Rule, concatenate with student ID 27688
        String studentId = "27688";
        System.out.println("=== STOCK REPORT " + studentId + " ===");
        System.out.println("Report Date: " + reportDate + " " + studentId);
        System.out.println("Total items in stock: " + totalQty + " " + studentId);
        System.out.println("Total stock value: " + totalValue + " " + studentId);
        System.out.println("Total sold (this period): " + totalSold + " " + studentId);
        System.out.println("Remarks: " + remarks + " " + studentId);
        System.out.println("==============================");
    }
}
