package ID_27688.Q4;
public class Inspection {
    private String inspectorName;
    private String status;
    private String remarks;

    public Inspection(String inspectorName, String status, String remarks) {
        this.inspectorName = inspectorName;
        if(!status.equals("Passed") && !status.equals("Failed"))
            throw new IllegalArgumentException("Status must be Passed/Failed");
        this.status = status;
        this.remarks = remarks;
    }
}
