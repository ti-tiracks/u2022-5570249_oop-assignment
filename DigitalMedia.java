public class DigitalMedia extends Resource {
    private final String format;
    private final String url;

    public DigitalMedia(String id, String title, int year, String format, String url) {
        super(id, title, year);
        this.format = format;
        this.url = url;
    }

    public String getFormat() {
        return format;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public int getLoanDuration() {
        return 7;
    }
}
