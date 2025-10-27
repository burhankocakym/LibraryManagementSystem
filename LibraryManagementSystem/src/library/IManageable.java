package library;

// Sistemin sahip olması gereken temel yönetim yeteneklerini tanımlayan bir sözleşmedir.
public interface IManageable {

    // Sisteme yeni bir materyal ekler.
    void addItem(LibraryItem item);

    // Sistemden bir materyali başlığına göre siler.
    void removeItem(String title);

    // Sistemdeki tüm materyalleri listeler.
    void listItems();

    // Sistemden bir üyeyi ID'sine göre siler.
    void removeMember(String memberId);
}