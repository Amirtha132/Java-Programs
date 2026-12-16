//10.Library Management
import java.util.*;
class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
        System.out.println("LibraryItem created");
    }

    
    LibraryItem() {
        id = 0;
        title = "Not Assigned";
        year = 0;
        count++;
        System.out.println("Placeholder item created");
    }


    LibraryItem(LibraryItem item) {
        id = item.id;
        title = item.title;
        year = item.year;
        count++;
        System.out.println("LibraryItem copied");
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year, String author,
                  int pages, int edition, boolean isRestricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    ReferenceBook() {
        super();
        edition = 0;
        isRestricted = true;
    }

    ReferenceBook(ReferenceBook r) {
        super(r);
        edition = r.edition;
        isRestricted = r.isRestricted;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    double lateFee(int days) {
        return -1; // Cannot be borrowed
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }

    Magazine(Magazine m) {
        super(m);
        issueNumber = m.issueNumber;
        publisher = m.publisher;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days * 1;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        
        Book b = new Book(101, "Java Programming", 2024,
                          "James Gosling", 500);

        ReferenceBook r = new ReferenceBook(102, "Computer Science",
                          2025, "John Smith", 800, 3, true);

        Magazine m = new Magazine(103, "Technology Today", 2026,
                                  15, "Tech Publications");

        
        Book b2 = new Book();

        
        Magazine m2 = new Magazine(m);

        
        items.add(b);
        items.add(r);
        items.add(m);
        items.add(b2);
        items.add(m2);

        int days = 5;

        System.out.println("\n--- LIBRARY REPORT ---");

        for (LibraryItem item : items) {

            System.out.println("\n--------------------");

            item.display();

            double fee = item.lateFee(days);

            if (fee == -1) {
                System.out.println("Late Fee: Cannot be borrowed");
            } else {
                System.out.println("Late Fee: Rs." + fee);
            }
        }

        System.out.println("\nTotal Library Items Created: " + LibraryItem.count);
    }
}
