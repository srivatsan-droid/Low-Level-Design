package OOPSRevision;

class Book {
    String title;
    String author;
    double price;

    public Book(String title,String author,double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public void display() {
        System.out.println(title + " by " + author + " - Rs." + price);
    }
}
public class BookMain {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James", 450.0);
        Book b2 = new Book("Clean Code", "Robert Martin", 899.0);
        Book b3 = new Book("Head First OOP", "Kathy Sierra", 650.0);

        Book[] books = { b1, b2, b3 };

        Book mostExpensive = books[0];           // assume first is the max
        for (int i = 1; i < books.length; i++) {
            if (books[i].price > mostExpensive.price) {
                mostExpensive = books[i];
            }
        }

        System.out.println("Most expensive book:");
        mostExpensive.display();
    }
}
