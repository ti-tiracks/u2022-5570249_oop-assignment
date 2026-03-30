public class Book extends Resource implements Borrowable {
    private final String author;
    private final String isbn;
    private String currentBorrowerId;

    public Book(String id, String title, int year, String author, String isbn) {
        super(id, title, year);
        this.author = author;
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public boolean borrowItem(String patronId) {
        if (!isAvailable()) {
            return false;
        }
        setAvailable(false);
        this.currentBorrowerId = patronId;
        return true;
    }

    @Override
    public void returnItem() {
        setAvailable(true);
        this.currentBorrowerId = null;
    }

    public String getCurrentBorrowerId() {
        return currentBorrowerId;
    }
}
