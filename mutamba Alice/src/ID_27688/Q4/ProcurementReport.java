package ID_27688.Q4;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public final class ProcurementReport {
    private Date reportDate;
    private String summary;
    private List<Invoice> invoices = new ArrayList<>();

    public ProcurementReport(String summary) {
        this.reportDate = new Date();
        this.summary = summary;
    }

    public void addInvoice(Invoice invoice) {
        invoices.add(invoice);
    }

    public double calculateTotal() {
        double total = 0;
        for(Invoice inv : invoices) {
            total += inv.getInvoiceAmount();
        }
        return total;
    }
}
