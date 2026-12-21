package library;

public class Student {
    private String name;
    private int age;
    private int books;

    public Student() {
        this.name = "No name";
        this.age = 0;
        this.books = 0;
    }

    public Student(String name, int age, int books) {
        this.name = name;
        this.age = age;
        this.books = books;
    }

    public void takeBook() {
        if (books < 3) {
            books++;
            System.out.println(name + " took a book");
        } else {
            System.out.println(name + " already has 3 books");
        }
    }

    public String getInfo() {
        return name + ", age: " + age + ", books: " + books;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Error: wrong age");
        }
    }

    public int getBooks() {
        return books;
    }

    public void setBooks(int books) {
        this.books = books;
    }
}
