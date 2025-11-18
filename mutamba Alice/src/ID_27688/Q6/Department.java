package ID_27688.Q6;

public class Department extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                      java.util.Date createdDate, java.util.Date updatedDate,
                      String deptName, String deptCode, String managerName) {
        super(id, orgName, orgCode, rssbNumber, contactEmail, createdDate, updatedDate);
        setDeptName(deptName);
        setDeptCode(deptCode);
        setManagerName(managerName);
    }

    public void setDeptName(String deptName) {
        if(deptName == null || deptName.isEmpty()) throw new IllegalArgumentException("Department name cannot be empty");
        this.deptName = deptName;
    }

    public void setDeptCode(String deptCode) {
        if(deptCode == null || deptCode.length() != 3) throw new IllegalArgumentException("Dept code must be 3 chars");
        this.deptCode = deptCode;
    }

    public void setManagerName(String managerName) {
        if(managerName == null || managerName.isEmpty()) throw new IllegalArgumentException("Manager name cannot be empty");
        this.managerName = managerName;
    }

    // Getters
    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }
    public String getManagerName() { return managerName; }
}
