package ID_27688.Q6;

import java.util.Date;

public class Organization {
    private int id;
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;
    private Date createdDate;
    private Date updatedDate;

    public Organization(int id, String orgName, String orgCode, String rssbNumber, String contactEmail, Date createdDate, Date updatedDate) {
        setId(id);
        setOrgCode(orgCode);
        setRssbNumber(rssbNumber);
        setContactEmail(contactEmail);
        if(orgName == null || orgName.isEmpty()) throw new IllegalArgumentException("Organization name cannot be empty");
        if(createdDate == null || updatedDate == null) throw new IllegalArgumentException("Dates cannot be null");

        this.orgName = orgName;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public void setId(int id) {
        if(id <= 0) throw new IllegalArgumentException("ID must be > 0");
        this.id = id;
    }

    public void setOrgCode(String orgCode) {
        if(orgCode == null || orgCode.length() < 3) throw new IllegalArgumentException("Org code must be at least 3 chars");
        this.orgCode = orgCode;
    }

    public void setRssbNumber(String rssbNumber) {
        if(!rssbNumber.matches("\\d{8}")) throw new IllegalArgumentException("RSSB Number must be 8 digits");
        this.rssbNumber = rssbNumber;
    }

    public void setContactEmail(String contactEmail) {
        if(!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) throw new IllegalArgumentException("Invalid email");
        this.contactEmail = contactEmail;
    }

    // Getters
    public int getId() { return id; }
    public String getOrgName() { return orgName; }
    public String getOrgCode() { return orgCode; }
    public String getRssbNumber() { return rssbNumber; }
    public String getContactEmail() { return contactEmail; }
    public Date getCreatedDate() { return createdDate; }
    public Date getUpdatedDate() { return updatedDate; }
}
