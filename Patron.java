public class Patron {
    private String patronId;
    private String name;
    private String email;

    public Patron(String patronId, String name, String email) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
    }

    public String getPatronId() {
        return patronId;
    }

    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean borrow(Borrowable item) {
        return item.borrowItem(patronId);
    }

    public void returnItem(Borrowable item) {
        item.returnItem();
    }

    public boolean verifyAccount() {
        return true;
    }
}
