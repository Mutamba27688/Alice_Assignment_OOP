package ID_27688.Q3;

import java.time.LocalDate;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, LocalDate createdDate, LocalDate updatedDate,
                        String authorityName, String region, String email) throws TaxDataException {
        super(id, createdDate, updatedDate);
        if (authorityName == null || authorityName.isBlank()) throw new TaxDataException("authorityName required");
        if (region == null || region.isBlank()) throw new TaxDataException("region required");
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) throw new TaxDataException("invalid email");
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }

    public String getAuthorityName() { return authorityName; }
    public String getRegion() { return region; }
    public String getEmail() { return email; }
}

