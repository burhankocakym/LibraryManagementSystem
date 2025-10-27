package library;

// Uygulamanın başlangıç noktasıdır ve LibrarySystem sınıfını test eder.
public class Main {

    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        System.out.println("--- Kütüphane Yönetim Sistemi Başlatılıyor ---");

        // 1. Örnek Veri Ekleme
        System.out.println("\n[TEST] Veriler ekleniyor...");
        library.addItem(new Book("Yapay Zeka 101", "Can Gür", 2023));
        library.addItem(new Book("Derin Öğrenme", "Elif Kaya", 2024));
        library.addMember(new LibraryMember("Ayşe Yılmaz", "", "M001"));
        library.addMember(new LibraryMember("Ali Can", "", "M002"));

        // 2. Başarılı Ödünç Alma ve İade Testleri
        System.out.println("\n[TEST] Başarılı ödünç alma ve iade senaryosu...");
        library.borrowBook("Yapay Zeka 101", "M001");
        library.borrowBook("Derin Öğrenme", "M002");
        library.returnBook("Yapay Zeka 101");

        // 3. Başarısız Senaryo Testleri
        System.out.println("\n[TEST] Hatalı senaryolar...");
        library.borrowBook("Yapay Zeka 101", "M002");      // Zaten iade edilmiş kitabı başka biri alabilir mi? Evet.
        library.borrowBook("Derin Öğrenme", "M001");        // Başkası tarafından alınmış kitabı alabilir mi? Hayır.
        library.borrowBook("Var Olmayan Kitap", "M001"); // Olmayan kitap denemesi.
        library.returnBook("Yapay Zeka 101");               // Zaten iade edilmiş kitabı iade edebilir mi? Hayır.

        // 4. Son Durumu Görüntüleme
        System.out.println("\n[SONUÇ] Nihai durum listeleniyor...");
        library.listItems();
        library.listMembers();
        library.listTransactions();
    }
}