package library;

// Kütüphanedeki her türlü materyal için ortak özellikleri tanımlayan soyut temel sınıf.
public abstract class LibraryItem {

    private final String title;
    private final String author;
    private final int year;

    public LibraryItem(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // --- Getters ---

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    // Materyal bilgilerini görüntülemek için alt sınıflarca uygulanmalıdır.
    public abstract void displayInfo();
}