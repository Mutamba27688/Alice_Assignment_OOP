package ID_27688.Q4;

import java.util.Date;

public class Delivery {
    private Date deliveryDate;
    private String deliveredBy;

    public Delivery(Date deliveryDate, String deliveredBy) {
        if(deliveryDate == null || deliveredBy == null)
            throw new IllegalArgumentException("Delivery date and deliveredBy cannot be null");
        this.deliveryDate = deliveryDate;
        this.deliveredBy = deliveredBy;
    }
}
