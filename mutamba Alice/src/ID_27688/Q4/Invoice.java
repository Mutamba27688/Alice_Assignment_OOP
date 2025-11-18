package ID_27688.Q4;

public class Invoice {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(String invoiceNo, double invoiceAmount) {
        this.invoiceNo = invoiceNo;
        setInvoiceAmount(invoiceAmount);
    }

    public void setInvoiceAmount(double amount) {
        if(amount <= 0) throw new IllegalArgumentException("Invoice amount must be > 0");
        this.invoiceAmount = amount;
    }

    public double getInvoiceAmount() {
        return invoiceAmount;
    }
}
