package ID_27688.Q5;

import java.util.Date;

public class LeaveRequest {
    private Date requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(Date requestDate, String reason, boolean approved) {
        if(reason == null || reason.isEmpty())
            throw new IllegalArgumentException("Reason cannot be empty");
        this.requestDate = requestDate;
        this.reason = reason;
        this.approved = approved;
    }
}
