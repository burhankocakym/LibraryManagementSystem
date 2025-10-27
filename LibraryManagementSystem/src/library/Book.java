package library;

// LibraryItem sınıfından türetilmiş, bir kitabı temsil eden somut sınıf.
public class Book extends LibraryItem {

    private boolean isBorrowed;

    public Book(String title, String author, int year) {
        super(title, author, year);
        this.isBorrowed = false;
    }

    // Kitabın ödünç alınma durumunu döndürür.
    public boolean isBorrowed() {
        return isBorrowed;
    }

    // Kitabın durumunu "ödünç alındı" olarak günceller.
    public void borrow() {
        this.isBorrowed = true;
    }

    // Kitabın durumunu "mevcut" olarak günceller.
    public void returnItem() {
        this.isBorrowed = false;
    }

    @Override
    public void displayInfo() {
        String status = isBorrowed ? "Ödünç Alındı" : "Mevcut";
        System.out.println("Kitap: " + getTitle() + " | Yazar: " + getAuthor() + " | Durum: " + status);
    }
}