import java.util.Scanner;

import library.Book;
import library.Library;
import library.Student;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Library library = new Library("City Library", "Astana", 100);
        System.out.println(library.getInfo());
        library.addBook();
        System.out.println(library.getInfo());

        Book[] books = new Book[3];
        books[0] = new Book("Abai Zholy", 5000, true);
        books[1] = new Book("Harry Potter", 7000, false);
        books[2] = new Book("The Little Prince", 2500, true);

        for (int i = 0; i < books.length; i++) {
            System.out.println(books[i].getInfo());
        }

        books[0].borrow();
        books[1].borrow();

        Book book = new Book();
        System.out.println("Before: " + book.getInfo());
        book.setTitle("Clean Code");
        book.setPrice(12000);
        System.out.println("After: " + book.getInfo());
        System.out.println("Title: " + book.getTitle());
        book.setPrice(-100);

        Student student = new Student();
        System.out.print("Enter name: ");
        student.setName(scanner.nextLine());
        System.out.print("Enter age: ");
        student.setAge(scanner.nextInt());
        System.out.println(student.getInfo());
        student.takeBook();
        System.out.println(student.getInfo());

        System.out.println("Total books: " + Book.getCount());

        scanner.close();
    }
}
