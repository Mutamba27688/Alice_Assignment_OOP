package ID_27688.Q4;

public class Product {
    String productName;
    private double unitPrice;
    private int quantity;

    public Product(String productName, double unitPrice, int quantity) {
        this.productName = productName;
        setUnitPrice(unitPrice);
        setQuantity(quantity);
    }

    public void setUnitPrice(double unitPrice) {
        if(unitPrice <= 0) throw new IllegalArgumentException("Unit price must be > 0");
        this.unitPrice = unitPrice;
    }

    public void setQuantity(int quantity) {
        if(quantity < 0) throw new IllegalArgumentException("Quantity must be >= 0");
        this.quantity = quantity;
    }

    public double getTotal() {
        return unitPrice * quantity;
    }
}
