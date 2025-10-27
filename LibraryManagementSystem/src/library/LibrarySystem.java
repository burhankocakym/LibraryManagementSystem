package library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Kütüphanenin tüm operasyonlarını yöneten ana sınıf.
public class LibrarySystem implements IManageable {

    // Kütüphanedeki tüm materyalleri (kitap, dergi vb.) saklayan liste.
    private final List<LibraryItem> items;
    // Kütüphaneye kayıtlı tüm üyeleri saklayan liste.
    private final List<LibraryMember> members;
    // Gerçekleşen tüm ödünç alma işlemlerini saklayan liste.
    private final List<BorrowTransaction> transactions;

    // LibrarySystem nesnesi oluşturulduğunda, listeleri başlatır.
    public LibrarySystem() {
        this.items = new ArrayList<>();
        this.members = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    // Sisteme yeni bir materyal ekler. IManageable arayüzünden gelir.
    @Override
    public void addItem(LibraryItem item) {
        items.add(item);
        System.out.println("[BİLGİ] Kitap eklendi: " + item.getTitle());
    }

    // Sistemden bir materyali başlığına göre siler. IManageable arayüzünden gelir.
    @Override
    public void removeItem(String title) {
        // removeIf metodu, belirtilen koşulu sağlayan elemanı listeden siler.
        if (items.removeIf(item -> item.getTitle().equalsIgnoreCase(title))) {
            System.out.println("[BAŞARI] Kitap silindi: " + title);
        } else {
            System.out.println("[HATA] Silinecek kitap bulunamadı: " + title);
        }
    }

    // Kütüphanedeki tüm materyalleri listeler. IManageable arayüzünden gelir.
    @Override
    public void listItems() {
        System.out.println("\n--- Kütüphane Envanteri ---");
        if (items.isEmpty()) {
            System.out.println("Kütüphanede hiç materyal yok.");
            return; // Metodu sonlandır.
        }
        // Listedeki her bir item için displayInfo() metodunu çağırır.
        for (LibraryItem item : items) {
            item.displayInfo();
        }
    }

    // Sistemden bir üyeyi ID'sine göre siler. IManageable arayüzünden gelir.
    @Override
    public void removeMember(String memberId) {
        if (members.removeIf(member -> member.getMemberId().equalsIgnoreCase(memberId))) {
            System.out.println("[BAŞARI] Üye silindi: " + memberId);
        } else {
            System.out.println("[HATA] Silinecek üye bulunamadı: " + memberId);
        }
    }

    // Sisteme yeni bir üye ekler.
    public void addMember(LibraryMember member) {
        members.add(member);
        System.out.println("[BİLGİ] Üye eklendi: " + member.getFullName());
    }

    // Sistemdeki tüm üyeleri listeler.
    public void listMembers() {
        System.out.println("\n--- Üye Listesi ---");
        if (members.isEmpty()) {
            System.out.println("Sistemde kayıtlı üye yok.");
            return;
        }
        for (LibraryMember member : members) {
            member.displayPersonInfo();
        }
    }

    // Bir üyenin bir kitabı ödünç almasını sağlar.
    public void borrowBook(String title, String memberId) {
        // Önce kitabı ve üyeyi yardımcı metotlarla bulmaya çalışır.
        Book bookToBorrow = findBookByTitle(title);
        LibraryMember member = findMemberById(memberId);

        // Kitap bulunamadıysa hata mesajı ver ve metodu bitir.
        if (bookToBorrow == null) {
            System.out.println("[HATA] Kitap bulunamadı: " + title);
            return;
        }
        // Üye bulunamadıysa hata mesajı ver ve metodu bitir.
        if (member == null) {
            System.out.println("[HATA] Üye bulunamadı: " + memberId);
            return;
        }

        // Kitap zaten ödünç alınmışsa, işlemi engelle.
        if (bookToBorrow.isBorrowed()) {
            System.out.println("[HATA] Bu kitap zaten ödünç alınmış: " + title);
            return;
        }

        // Tüm kontroller başarılıysa, kitabı ödünç alınmış olarak işaretle.
        bookToBorrow.borrow();
        // Yeni bir işlem oluştur ve işlem listesine ekle.
        transactions.add(new BorrowTransaction(bookToBorrow, member, LocalDate.now()));
        System.out.println("[BAŞARI] Kitap " + member.getFullName() + " tarafından ödünç alındı: " + title);
    }

    // Ödünç alınmış bir kitabın iade edilmesini sağlar.
    public void returnBook(String title) {
        BorrowTransaction transactionToUpdate = null;
        // Tüm işlemler arasında, iade edilecek kitabı içeren aktif işlemi ara.
        for (BorrowTransaction transaction : transactions) {
            if (transaction.getBook().getTitle().equalsIgnoreCase(title) && transaction.getBook().isBorrowed()) {
                transactionToUpdate = transaction;
                break; // İşlem bulundu, aramayı durdur.
            }
        }

        // Eğer uygun bir işlem bulunduysa...
        if (transactionToUpdate != null) {
            // Kitabın durumunu "mevcut" olarak güncelle.
            transactionToUpdate.getBook().returnItem();
            // İşleme güncel iade tarihini ekle.
            transactionToUpdate.setReturnDate(LocalDate.now());
            System.out.println("[BAŞARI] Kitap iade edildi: " + title);
        } else {
            // Uygun işlem bulunamadıysa hata ver.
            System.out.println("[HATA] İade edilecek aktif bir ödünç işlemi bulunamadı: " + title);
        }
    }

    // Tüm ödünç alma ve iade işlemlerini listeler.
    public void listTransactions() {
        System.out.println("\n--- İşlem Geçmişi ---");
        if (transactions.isEmpty()) {
            System.out.println("Henüz hiç işlem yapılmamış.");
            return;
        }
        for (BorrowTransaction transaction : transactions) {
            transaction.displayTransactionInfo();
        }
    }

    // Koleksiyon içinde başlığa göre bir kitap arar. Sadece bu sınıf içinden erişilebilir.
    private Book findBookByTitle(String title) {
        for (LibraryItem item : items) {
            // Elemanın bir Kitap olduğundan emin ol.
            if (item instanceof Book) {
                Book book = (Book) item; // Tür dönüşümü yap.
                // Başlıklar eşleşiyorsa, kitabı döndür.
                if (book.getTitle().equalsIgnoreCase(title)) {
                    return book;
                }
            }
        }
        return null; // Kitap bulunamadıysa null döndür.
    }

    // Koleksiyon içinde ID'ye göre bir üye arar. Sadece bu sınıf içinden erişilebilir.
    private LibraryMember findMemberById(String memberId) {
        for (LibraryMember member : members) {
            // ID'ler eşleşiyorsa, üyeyi döndür.
            if (member.getMemberId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }
        return null; // Üye bulunamadıysa null döndür.
    }
}