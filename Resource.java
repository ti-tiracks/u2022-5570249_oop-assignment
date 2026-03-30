public abstract class Resource {
    private final String id;
    private final String title;
    private final int year;
    private boolean available;

    protected Resource(String id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public boolean isAvailable() {
        return available;
    }

    protected void setAvailable(boolean available) {
        this.available = available;
    }

    public int getLoanDuration() {
        return 14;
    }
}
