package ID_27688.Q5;

import java.util.Date;

public class ClassSession {
    private Date sessionDate;
    private String topic;

    public ClassSession(Date sessionDate, String topic) {
        if(sessionDate == null || topic == null || topic.isEmpty())
            throw new IllegalArgumentException("Session date and topic cannot be null");
        this.sessionDate = sessionDate;
        this.topic = topic;
    }
}
