//Q8. Library Management System
class Book {

    int isbn;
    String title;
    String author;

    static int totalBooks = 0;

    
    static {
        System.out.println("Library Management System is Ready");
    }

    
    Book(int i, String t, String a) {
        isbn = i;
        title = t;
        author = a;
        totalBooks++;
    }

    
    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    
    static void displayCount() {
        System.out.println("Total Books: " + totalBooks);
    }
}

public class LibraryApp {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming", "James");
        Book b2 = new Book(102, "Python Basics", "Guido");
        Book b3 = new Book(103, "C Programming", "Dennis");

        System.out.println("\nBook Details:");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();
        System.out.println();

        
        Book.displayCount();
    }
}
