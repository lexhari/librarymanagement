package MP01;

import java.time.LocalDate;

public class Book implements Comparable<Book>{
    private String title;
    private String author;
    private String publicationDate;
    private boolean isBorrowed;
    private LocalDate borrowedDate;

    public Book(String title, String author, String publicationDate) {
        this.title = title;
        this.author = author;
        this.publicationDate = publicationDate;
        this.isBorrowed = false;
        this.borrowedDate = null;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublicationDate() {
        return publicationDate;
    }
    
    public LocalDate getBorrowedDate() {
        return (LocalDate) borrowedDate;
    }

    public void setBorrowedDate(LocalDate borrowedDate) {
        this.borrowedDate = borrowedDate;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean isBorrowed) {
        this.isBorrowed = isBorrowed;
    }
    
    @Override
    public int compareTo(Book other) {
        return this.title.compareTo(other.title);
    }
}
