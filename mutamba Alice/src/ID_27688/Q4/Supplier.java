package ID_27688.Q4;

public class Supplier {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(String supplierName, String supplierTIN, String contact) {
        this.supplierName = supplierName;
        setSupplierTIN(supplierTIN);
        setContact(contact);
    }

    public void setSupplierTIN(String tin) {
        if(!tin.matches("\\d{9}"))
            throw new IllegalArgumentException("TIN must be 9 digits");
        this.supplierTIN = tin;
    }

    public void setContact(String contact) {
        if(!contact.matches("\\+?\\d{7,15}"))
            throw new IllegalArgumentException("Invalid phone number");
        this.contact = contact;
    }
}
