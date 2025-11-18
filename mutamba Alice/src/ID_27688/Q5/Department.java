package ID_27688.Q5;

public class Department extends Institution {
    private String departmentName;
    private String departmentHead;

    public Department(int id, String institutionName, String code, String address, String departmentName, String departmentHead) {
        super(id, institutionName, code, address);
        setDepartmentName(departmentName);
        setDepartmentHead(departmentHead);
    }

    public void setDepartmentName(String departmentName) {
        if(departmentName == null || departmentName.isEmpty())
            throw new IllegalArgumentException("Department name cannot be empty");
        this.departmentName = departmentName;
    }

    public void setDepartmentHead(String departmentHead) {
        if(departmentHead == null || departmentHead.isEmpty())
            throw new IllegalArgumentException("Department head cannot be empty");
        this.departmentHead = departmentHead;
    }
}
