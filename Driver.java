import java.util.List;

public class Driver {
    public static void main(String[] args) {
        Library library = new Library();

        Book bookOne = new Book("B-100", "Clean Code", 2008, "Robert C. Martin", "9780132350884");
        Book bookTwo = new Book("B-101", "Effective Java", 2018, "Joshua Bloch", "9780134685991");
        Book bookThree = new Book("B-102", "Design Patterns", 1994, "Erich Gamma", "9780201633610");
        DigitalMedia dmOne = new DigitalMedia("D-200", "Java Concurrency Lecture", 2022, "video", "https://media.example.edu/java-concurrency");
        DigitalMedia dmTwo = new DigitalMedia("D-201", "Algorithms eBook", 2020, "ebook", "https://library.example.edu/algorithms-ebook");

        library.addResource(bookOne);
        library.addResource(bookTwo);
        library.addResource(bookThree);
        library.addResource(dmOne);
        library.addResource(dmTwo);

        Patron patron = new Patron("P-300", "Avery Lane", "avery.lane@techforward.edu");

        Book newBook = new Book("B-103", "Refactoring", 2019, "Martin Fowler", "9780134757599");
        library.addResource(newBook);

        boolean borrowed = patron.borrow(newBook);
        System.out.println("Borrowed Refactoring: " + borrowed);

        List<Resource> byTitle = library.searchResource("Java");
        System.out.println("Search by title 'Java' results: " + byTitle.size());

        List<Resource> byAuthorYear = library.searchResource("Joshua Bloch", 2018);
        System.out.println("Search by author/year results: " + byAuthorYear.size());

        System.out.println("Book loan duration: " + bookOne.getLoanDuration());
        System.out.println("Digital media loan duration: " + dmOne.getLoanDuration());
    }
}
