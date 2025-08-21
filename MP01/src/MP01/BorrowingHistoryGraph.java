package MP01;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class BorrowingHistoryGraph {
    private Map<Borrower, List<Book>> adjacencyList;

    public BorrowingHistoryGraph() {
        adjacencyList = new HashMap<>();
    }

    public void addToHistory(Borrower borrower, Book book) {
        adjacencyList.putIfAbsent(borrower, new LinkedList<>());
        adjacencyList.get(borrower).add(book);
    }

    public void displayGraph() {
        for (Map.Entry<Borrower, List<Book>> entry : adjacencyList.entrySet()) {
            System.out.print(entry.getKey().getName() + " → ");
            for (Book book : entry.getValue()) {
                System.out.print(book.getTitle() + " → ");
            }
            System.out.println("null");
        }
    }
}
