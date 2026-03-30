public interface Borrowable {
    boolean borrowItem(String patronId);
    void returnItem();
    boolean isAvailable();
}
