package library;

import java.time.LocalDate;

// Tek bir ödünç alma işlemini temsil eden veri sınıfı.
public class BorrowTransaction {

    private final Book book;
    private final LibraryMember member;
    private final LocalDate borrowDate;
    private LocalDate returnDate;

    public BorrowTransaction(Book book, LibraryMember member, LocalDate borrowDate) {
        this.book = book;
        this.member = member;
        this.borrowDate = borrowDate;
        this.returnDate = null;
    }

    // --- Getters & Setters ---

    public Book getBook() {
        return book;
    }

    public LibraryMember getMember() {
        return member;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void displayTransactionInfo() {
        String returnStatus = (returnDate == null) ? "Henüz İade Edilmedi" : "İade Tarihi: " + returnDate;
        System.out.println("Kitap: " + book.getTitle() + " | Üye: " + member.getFullName() + " | Alış: " + borrowDate + " | Durum: " + returnStatus);
    }
}