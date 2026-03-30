public class LoanRecord {
    private final String recordId;
    private final String patronId;
    private final String resourceId;
    private final String borrowDate;
    private final String dueDate;

    public LoanRecord(String recordId, String patronId, String resourceId, String borrowDate, String dueDate) {
        this.recordId = recordId;
        this.patronId = patronId;
        this.resourceId = resourceId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getPatronId() {
        return patronId;
    }

    public String getResourceId() {
        return resourceId;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public String getDueDate() {
        return dueDate;
    }
}
