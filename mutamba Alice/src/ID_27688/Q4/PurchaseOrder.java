package ID_27688.Q4;

import java.util.Date;

public class PurchaseOrder {
    private String poNumber;
    private Date orderDate;
    private double totalAmount;

    public PurchaseOrder(String poNumber, Date orderDate, double totalAmount) {
        this.poNumber = poNumber;
        this.orderDate = orderDate;
        setTotalAmount(totalAmount);
    }

    public void setTotalAmount(double totalAmount) {
        if(totalAmount <= 0) throw new IllegalArgumentException("Total must be > 0");
        this.totalAmount = totalAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
