package ID_27688.Q1;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Inventory extends Sale {
    private List<StockItem> items;
    private double stockValue; // total value

    public Inventory(int id, LocalDate createdDate, LocalDate updatedDate,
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
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName);
        items = new ArrayList<>();
        computeStockValue();
    }

    public void addItem(StockItem item) {
        if (item == null) throw new IllegalArgumentException("item required");
        items.add(item);
        computeStockValue();
    }

    public List<StockItem> getItems() { return items; }

    public void computeStockValue() {
        double total = 0.0;
        for (StockItem s : items) {
            Product p = s; // StockItem extends Product
            total += p.getUnitPrice() * s.getQuantityAvailable();
        }
        this.stockValue = total;
    }

    public double getStockValue() { return stockValue; }

    public int totalItemsCount() {
        int tot = 0;
        for (StockItem s : items) tot += s.getQuantityAvailable();
        return tot;
    }
}
