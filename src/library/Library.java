package library;

public class Library {
    private String name;
    private String city;
    private int bookCount;

    public Library() {
        this.name = "No name";
        this.city = "No city";
        this.bookCount = 0;
    }

    public Library(String name, String city, int bookCount) {
        this.name = name;
        this.city = city;
        this.bookCount = bookCount;
    }

    public void addBook() {
        bookCount++;
    }

    public String getInfo() {
        return name + ", " + city + ", books: " + bookCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getBookCount() {
        return bookCount;
    }

    public void setBookCount(int bookCount) {
        this.bookCount = bookCount;
    }
}
