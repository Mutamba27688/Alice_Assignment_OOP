package ID_27688.Q6;

import java.util.Date;

public class PayrollPeriod {
    private int month;
    private int year;
    private Date startDate;
    private Date endDate;

    public PayrollPeriod(int month, int year, Date startDate, Date endDate) {
        setMonth(month);
        setYear(year);
        if(startDate == null || endDate == null) throw new IllegalArgumentException("Start and End date cannot be null");
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void setMonth(int month) {
        if(month < 1 || month > 12) throw new IllegalArgumentException("Month must be 1-12");
        this.month = month;
    }

    public void setYear(int year) {
        if(year < 2000) throw new IllegalArgumentException("Year must be >= 2000");
        this.year = year;
    }

    // Getters
    public int getMonth() { return month; }
    public int getYear() { return year; }
    public Date getStartDate() { return startDate; }
    public Date getEndDate() { return endDate; }
}
