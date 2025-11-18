package ID_27688.Q4;

import java.util.Date;

public class Organization {
    private int id;
    private Date createdDate;
    private Date updatedDate;
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, String orgName, String address, String contactEmail) {
        setId(id);
        this.orgName = orgName;
        this.address = address;
        setContactEmail(contactEmail);
        this.createdDate = new Date();
        this.updatedDate = new Date();
    }

    public void setId(int id) {
        if(id <= 0) throw new IllegalArgumentException("ID must be > 0");
        this.id = id;
    }

    public void setContactEmail(String contactEmail) {
        if(!contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$"))
            throw new IllegalArgumentException("Invalid email");
        this.contactEmail = contactEmail;
    }
}

