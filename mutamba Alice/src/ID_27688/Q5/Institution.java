package ID_27688.Q5;

public class Institution {
    private int id;
    private String institutionName;
    private String code;
    private String address;

    public Institution(int id, String institutionName, String code, String address) {
        setId(id);
        this.institutionName = institutionName;
        setCode(code);
        this.address = address;
    }

    public void setId(int id) {
        if(id <= 0) throw new IllegalArgumentException("ID must be > 0");
        this.id = id;
    }

    public void setCode(String code) {
        if(code == null || code.length() < 3)
            throw new IllegalArgumentException("Code must be at least 3 characters");
        this.code = code;
    }
}

