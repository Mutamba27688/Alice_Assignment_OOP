package ID_27688.Q1;

import java.time.LocalDate;

public class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber; // expect 10 digits

    public Warehouse(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        if (warehouseName == null || warehouseName.isEmpty()) throw new IllegalArgumentException("warehouseName required");
        if (location == null || location.isEmpty()) throw new IllegalArgumentException("location required");
        if (contactNumber == null || !contactNumber.matches("\\d{10}")) throw new IllegalArgumentException("phone must be 10 digits");
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    public String getWarehouseName() { return warehouseName; }
    public String getLocation() { return location; }
    public String getContactNumber() { return contactNumber; }
}
