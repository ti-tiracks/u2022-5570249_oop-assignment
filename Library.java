import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library implements OverdueReportProvider {
    private final List<Resource> catalog = new ArrayList<>();
    private final List<LoanRecord> loanLedger = new ArrayList<>();

    public void addResource(Resource resource) {
        catalog.add(resource);
    }

    public List<Resource> searchResource(String title) {
        List<Resource> matches = new ArrayList<>();
        for (Resource candidate : catalog) {
            if (candidate.getTitle().toLowerCase().contains(title.toLowerCase())) {
                matches.add(candidate);
            }
        }
        return matches;
    }

    public List<Resource> searchResource(String author, int year) {
        List<Resource> matches = new ArrayList<>();
        for (Resource candidate : catalog) {
            if (candidate instanceof Book) {
                Book book = (Book) candidate;
                if (book.getAuthor().equalsIgnoreCase(author) && book.getYear() == year) {
                    matches.add(book);
                }
            }
        }
        return matches;
    }

    public boolean borrowResource(Patron patron, String resourceId) {
        if (!patron.verifyAccount()) {
            return false;
        }
        for (Resource candidate : catalog) {
            if (candidate.getId().equals(resourceId) && candidate instanceof Borrowable) {
                Borrowable loanable = (Borrowable) candidate;
                if (loanable.borrowItem(patron.getPatronId())) {
                    LocalDate borrowDate = LocalDate.now();
                    LocalDate dueDate = borrowDate.plusDays(candidate.getLoanDuration());
                    loanLedger.add(new LoanRecord(
                            "LR-" + (loanLedger.size() + 1),
                            patron.getPatronId(),
                            candidate.getId(),
                            borrowDate.toString(),
                            dueDate.toString()
                    ));
                    return true;
                }
            }
        }
        return false;
    }

    public boolean returnResource(Patron patron, String resourceId) {
        for (Resource candidate : catalog) {
            if (candidate.getId().equals(resourceId) && candidate instanceof Borrowable) {
                Borrowable loanable = (Borrowable) candidate;
                loanable.returnItem();
                return true;
            }
        }
        return false;
    }

    public List<LoanRecord> getLoanRecords() {
        return new ArrayList<>(loanLedger);
    }

    @Override
    public String generateOverdueItemsReport() {
        return "Overdue report generated for " + loanLedger.size() + " active loan(s).";
    }
}
