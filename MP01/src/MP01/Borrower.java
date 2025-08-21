package MP01;

import java.util.LinkedList;
import java.util.List;

public class Borrower implements Comparable<Borrower> {
    private String name;
    private List<Book> borrowedBooks;

    public Borrower(String name) {
        this.name = name;
        this.borrowedBooks = new LinkedList<>();
    }

    public String getName() {
        return name;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }
    
    @Override
    public int compareTo(Borrower other) {
        return this.name.compareTo(other.name);
    }
}
