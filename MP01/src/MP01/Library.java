package MP01;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Library {
	private List<Book> books;
	private List<Borrower> borrowers;
	private HashMap<String, Queue<String>> reservations;

	private BookBST bookTree;
	private BorrowerBST borrowerTree;
	private BorrowingHistoryGraph borrowingHistoryGraph;
    
	private static final Scanner scanner = new Scanner(System.in);
	private static final double FINE_PER_DAY = 10;

	public Library() {
    	// BASIC ADTs
		this.books = new LinkedList<>();
		this.borrowers = new LinkedList<>();
		this.reservations = new HashMap<>();
        
		this.bookTree = new BookBST();	// TREES
		this.borrowerTree = new BorrowerBST();
		this.borrowingHistoryGraph = new BorrowingHistoryGraph(); // GRAPH
        
        // Initialize with some books and borrowers for testing
		addBook("1984", "George Orwell", "1949");
		addBook("To Kill a Mockingbird", "Harper Lee", "1960");
		addBook("The Great Gatsby", "F. Scott Fitzgerald", "1925");
		addBook("Pride and Prejudice", "Jane Austen", "1813");
		addBook("The Catcher in the Rye", "J.D. Salinger", "1951");
        
		registerBorrower("John Doe");
		registerBorrower("Jane Smith");
    }
    
    // CHECKOUT AND RETURN
    
	public void checkoutBook(String title, String borrowerName) {
		Book book = bookTree.search(title);
		Borrower borrower = borrowerTree.search(borrowerName);
		if (book != null && !book.isBorrowed()) {	// If book is available and book is not borrowed
			Queue<String> queue = reservations.get(title);
			if (queue != null && !queue.isEmpty()) {	// If queue is not empty
				if (!queue.peek().equals(borrowerName)) {	// If first in queue is not the borrower's name
					System.out.println(borrowerName + " is not the first in the reservation queue for " + title + ".");	// Notify librarian
					return;
				}
				queue.poll();  // Remove the first person in the queue
			}
			book.setBorrowed(true);		// For late fee
			book.setBorrowedDate(LocalDate.now());
			borrowingHistoryGraph.addToHistory(borrower, book);		// Update borrower's history
			System.out.println(borrowerName + " checked out " + title + ".");
		} else {
			System.out.println("Book not found or already borrowed.");
		}
	}

    public void returnBook(String title, String borrowerName) {
        Book book = bookTree.search(title);
        if (book != null && book.isBorrowed()) {
            LocalDate borrowed = book.getBorrowedDate();
            LocalDate returned = LocalDate.parse("2024-06-18");		// In 5 days, for testing purposes
            long daysBorrowed = ChronoUnit.DAYS.between(borrowed, returned);
            double fine = daysBorrowed * FINE_PER_DAY;
            book.setBorrowed(false);
            book.setBorrowedDate(null);
            System.out.println(borrowerName + " returned " + title + ".");
            System.out.println("Total fine for " + daysBorrowed + " days: P" + fine);	// FINE CALCULATION

            // Check if there are reservations for this book
            if (reservations.containsKey(title) && !reservations.get(title).isEmpty()) {
                String nextBorrower = reservations.get(title).poll();
                System.out.println("The book " + title + " is reserved by " + nextBorrower + ". They may borrow the book now.");
            }
        } else {
            System.out.println("Book not found or not borrowed.");
        }
    }
    
    // RESERVATION AND QUEUE
    
    public void reserveBook(String title, String borrowerName) {
        Book book = bookTree.search(title);
        if (book != null) {
            Queue<String> queue = reservations.get(title);
            if (queue == null) {
                queue = new LinkedList<>();
                reservations.put(title, queue);
            }
            queue.add(borrowerName);
            System.out.println(borrowerName + " reserved the book " + title + ".");
        } else {
            System.out.println("Book not found.");
        }
    }
    
    // FINE MANAGEMENT

    public void feeManagement(String borrowerName) {
    	// borrowerName
    	// 1. VIEW BALANCE (display accumulated or total fine)
    	// 2. PAY BALANCE (deduct amountPaid from totalBalance)
    	// 3. EXIT
    	
    	//VISION NI PAY BALANCE:
    	// Situation: kunwari P100 total fine ni John Doe. tapos gusto niya bayaran yung P50 lang.
    			// OUTPUT: 
    	//			Amount paid:
    	// iinput natin P50
    			// OUTPUT:
    	//			Thank you for the payment!
    	//			Remaining balance for borrowerName: P50
    	//			*display options*
	}
    
    // SORT BOOKS (USE ANY SORTING ALGORITHM)

	public void sortBooksByTitle() {

	}
	
	public void sortBooksByAuthor() {
		
	}
	
	public void sortBooksByPubDate() {
		
	}
	
	// ADDERS

    public void registerBorrower(String borrowerName) {
    	Borrower borrower = new Borrower(borrowerName);
        borrowerTree.insert(borrower); // Will be pushed into TREE. Data used for book checkout, return, and reservation
        borrowers.add(borrower); // Will be pushed into LIST. Data used for sorting
        System.out.println(borrower.getName() + " has been registered as a new borrower.");
    }
    
    public void addBook(String title, String author, String pubyear) {
    	Book book = new Book(title, author, pubyear);
        bookTree.insert(book); // Will be pushed into TREE. Data used for book checkout, return, and reservation
        books.add(book); // Will be pushed into LIST. Data used for sorting
        System.out.println(book.getTitle() + " has been registered as a new book.");
    }
    
    // DISPLAYERS

	public void displayBooks() {
    	System.out.println("Select sorting criteria:");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. Publication Date");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
            	System.out.println("Books by Title (A-Z):");
                sortBooksByTitle(); // DI PA NAGAGAWA
                break;
            case 2:
            	System.out.println("Books by Author:");
                sortBooksByAuthor(); // DI PA NAGAGAWA
                break;
            case 3:
            	System.out.println("Books by Publication Year:");
                sortBooksByPubDate(); // DI PA NAGAGAWA
                break;
            default:
                System.out.println("Invalid choice. Displaying books sorted by title by default.");
                sortBooksByTitle();  // DI PA NAGAGAWA
                break;
        }
	}

	public void displayBorrowers() {	// Display basic ADT (list)
	    System.out.println("REGISTERED BORROWERS:");
	    for (Borrower borrower : borrowers) {
	        System.out.println(borrower.getName());
	    }
	}

	public void displayReservations() {		// Display queue
        System.out.println("RESERVATIONS:");
        if (!reservations.isEmpty()) {
        	for (String bookTitle : reservations.keySet()) {
                System.out.println(bookTitle + " is reserved by:");
                Queue<String> queue = reservations.get(bookTitle);
                for (String borrowerName : queue) {
                    System.out.println(" - " + borrowerName);
                }
            }
        } else {
        	System.out.println("There are no reservations at the moment.");
        }
        
    }
  
	public void displayBookTree() {		// Display Tree
	    System.out.println("TREE OF BOOKS:");
	    bookTree.display(); // DI KO PA TINETEST 
	}
	
    public void displayHistory() {		// Display Graph
        borrowingHistoryGraph.displayGraph();
    }

}
