# Kütüphane Yönetim Sistemi

Bu proje, Java programlama dilini ve Nesneye Yönelik Programlama (OOP) prensiplerini kullanarak geliştirilmiş basit bir komut satırı tabanlı kütüphane yönetim sistemidir. Sistem, kütüphanedeki kitapları ve üyeleri yönetme, kitap ödünç alma ve iade etme gibi temel işlevleri yerine getirir.

## Projenin Amacı

Bu projenin temel amacı, OOP'nin temel kavramları olan Kalıtım (Inheritance), Soyutlama (Abstraction), Çok Biçimlilik (Polymorphism) ve Kapsülleme (Encapsulation) prensiplerini pratik bir örnek üzerinde uygulamaktır.

## Özellikler

-   **Kitap Yönetimi:**
    -   Sisteme yeni kitap ekleme.
    -   Mevcut bir kitabı başlığına göre silme.
    -   Kütüphanedeki tüm kitapları ve mevcut durumlarını (Ödünç alındı/Mevcut) listeleme.
-   **Üye Yönetimi:**
    -   Sisteme yeni üye kaydetme.
    -   Mevcut bir üyeyi üye ID'sine göre silme.
    -   Tüm üyeleri listeleme.
-   **Ödünç Alma ve İade İşlemleri:**
    -   Bir üyenin bir kitabı ödünç almasını sağlama.
    -   Ödünç alınmış bir kitabın iade edilmesini sağlama.
    -   Gerçekleşen tüm ödünç alma ve iade işlemlerini işlem bazlı olarak listeleme.

## Proje Yapısı ve Kullanılan OOP Kavramları

Proje, birbirleriyle ilişkili sınıflardan oluşmaktadır ve OOP prensiplerini etkin bir şekilde kullanır:

-   **Soyutlama (Abstraction):**
    -   `LibraryItem` ve `Person` `abstract` sınıfları, "Kütüphane Materyali" ve "Kişi" gibi genel kavramları temsil eder. Bu sınıflar, alt sınıflar için ortak bir şablon oluşturur ve `displayInfo()` gibi metotların alt sınıflar tarafından doldurulmasını zorunlu kılar.
    -   `IManageable` arayüzü, bir sistemin sahip olması gereken "yönetim" yeteneklerini bir sözleşme olarak tanımlar. `addItem`, `removeItem` gibi metotları içerir.

-   **Kalıtım (Inheritance):**
    -   `Book` sınıfı, `LibraryItem` sınıfından türetilmiştir. Böylece bir "Kitap, bir Kütüphane Materyalidir" ilişkisi kurulmuştur.
    -   `LibraryMember` sınıfı, `Person` sınıfından türetilmiştir. Bu da "Kütüphane Üyesi, bir Kişidir" ilişkisini temsil eder.

-   **Çok Biçimlilik (Polymorphism):**
    -   `LibrarySystem` sınıfındaki `listItems()` metodu, `LibraryItem` türünden bir listeyi gezerken, her bir nesnenin kendi `displayInfo()` metodunu çağırır. Bu sayede, listedeki nesne `Book` ise `Book` sınıfının metodu çalışır, bu da çok biçimliliğin güzel bir örneğidir.

-   **Kapsülleme (Encapsulation):**
    -   Sınıflardaki veri alanları (`title`, `author`, `isBorrowed` vb.) `private` veya `protected` olarak tanımlanarak dışarıdan doğrudan erişime kapatılmıştır. Bu verilere erişim, sadece `public` metotlar (`getter`, `setter`) aracılığıyla kontrollü bir şekilde sağlanır.

## Nasıl Çalıştırılır?

1.  Proje dosyalarını bir Java IDE'sine (IntelliJ IDEA, Eclipse vb.) aktarın veya `javac` komutu ile derleyin.
2.  `Main.java` dosyasını çalıştırın.
3.  `Main.java` dosyasındaki `main` metodu içinde, örnek kullanımlar mevcuttur. Kitap ekleme, üye silme, ödünç alma gibi işlemleri bu dosya üzerinden test edebilirsiniz. Çıktılar, programın çalıştığı konsol ekranında görünecektir.
