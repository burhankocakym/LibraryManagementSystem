package library;

// Sistemdeki kişileri (üye, personel vb.) temsil eden soyut temel sınıf.
public abstract class Person {

    private final String name;
    private final String surname;

    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    // --- Getters ---

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getFullName() {
        return name + " " + surname;
    }

    // Kişi bilgilerini görüntülemek için alt sınıflarca uygulanmalıdır.
    public abstract void displayPersonInfo();
}