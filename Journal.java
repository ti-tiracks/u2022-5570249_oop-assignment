public class Journal extends Resource {
    private final int volume;
    private final int issue;

    public Journal(String id, String title, int year, int volume, int issue) {
        super(id, title, year);
        this.volume = volume;
        this.issue = issue;
    }

    public int getVolume() {
        return volume;
    }

    public int getIssue() {
        return issue;
    }
}
