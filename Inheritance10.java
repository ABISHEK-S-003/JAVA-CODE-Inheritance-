class LibraryItem {
    int id, year;
    String title;
    static int count = 0;

    LibraryItem() {
        count++;
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem l) {
        this(l.id, l.title, l.year);
    }

    double lateFee(int days) {
        return 0;
    }

    void display(int days) {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
        System.out.println("Late Fee: " + lateFee(days));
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

    Book(Book b) {
        this(b.id, b.title, b.year, b.author, b.pages);
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display(int days) {
        super.display(days);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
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

    double lateFee(int days) {
        return 0;
    }

    void display(int days) {
        super.display(days);
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
        System.out.println("Borrowing: Not allowed");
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

    Magazine(Magazine m) {
        this(m.id, m.title, m.year, m.issueNumber, m.publisher);
    }

    double lateFee(int days) {
        return days;
    }

    void display(int days) {
        super.display(days);
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

class Inheritance10 {
    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book(101, "Java", 2024, "James", 500),
            new ReferenceBook(102, "AI", 2025, "John", 600, 2, true),
            new Magazine(103, "Science", 2026, 10, "ABC"),
            new Book(104, "Python", 2023, "Mark", 300)
        };

        for (LibraryItem item : items) {
            System.out.println("\nLibrary Item:");
            item.display(5);
        }

        System.out.println("\nTotal Items Created: " + LibraryItem.count);
    }
}