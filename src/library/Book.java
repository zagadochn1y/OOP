package library;

public class Book {
    private String title;
    private double price;
    private boolean available;

    private static int count = 0;

    public Book() {
        this.title = "No title";
        this.price = 0;
        this.available = true;
        count++;
    }

    public Book(String title, double price, boolean available) {
        this.title = title;
        this.price = price;
        this.available = available;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public void borrow() {
        if (available) {
            available = false;
            System.out.println(title + " is taken");
        } else {
            System.out.println(title + " is not available");
        }
    }

    public String getInfo() {
        return title + ", price: " + price + ", available: " + available;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Error: price can not be negative");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
