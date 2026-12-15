class Book {
    int bookid;
    String title;
    String author;
    double price;

    static int totalBooks = 0;

    Book(int bookid, String title, String author, double price) {
        this.bookid = bookid;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("Book ID: " + bookid);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    void search(int id) {
        if (bookid == id) {
            System.out.println("Book found by ID:");
            display();
        }
    }

    void search(String bookTitle) {
        if (title.equalsIgnoreCase(bookTitle)) {
            System.out.println("Book found by title:");
            display();
        }
    }

    Book costlierBook(Book b) {
        if (this.price > b.price) {
            return this;
        } else {
            return b;
        }
    }
}

public class lab_program_2{
    public static void main(String[] args) {

        Book b1 = new Book(200, "Java", "Jack",2000);
        Book b2 = new Book(321, "Python", "Max",1000);
        Book b3 = new Book(463, "Javascript", "Jhon",8000);

        System.out.println("Book Details");
      

        b1.display();
        b2.display();
        b3.display();
        b2.search(200);
        b2.search("Python");

        Book costly = b1.costlierBook(b3);

        System.out.println("Costlier Book(b3):");
        costly.display();

        System.out.println("Total books created: " + Book.totalBooks);
    }
}