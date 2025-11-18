package ID_27688.Q3;

import java.time.LocalDate;

public abstract class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws TaxDataException {
        if (id <= 0) throw new TaxDataException("id must be > 0");
        if (createdDate == null || updatedDate == null) throw new TaxDataException("dates must not be null");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(LocalDate updatedDate) throws TaxDataException {
        if (updatedDate == null) throw new TaxDataException("updatedDate must not be null");
        this.updatedDate = updatedDate;
    }
}

