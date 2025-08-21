package MP01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("LIBRARY MANAGEMENT SYSTEM:");
            System.out.println("-----------------------");
            System.out.println("1. Checkout Book");
            System.out.println("2. Return Book");
            System.out.println("3. Reserve Book");
            System.out.println("-----------------------");
            System.out.println("4. Display Books"); // Sorting algorithm
            										// Di pa tapos
            System.out.println("5. Display Borrowers"); // Basic ADT
            System.out.println("6. Display Reservations"); // Queue
            System.out.println("-----------------------");
            System.out.println("7. Register New Book"); // Add to tree
            System.out.println("8. Register New Borrower"); // Add to tree
            System.out.println("9. Calculate Fines");
            System.out.println("-----------------------");
            System.out.println("10. Display Book Tree"); // Tree
            System.out.println("11. Display Borrower History Graph"); // Graph
            System.out.println("-----------------------");
            System.out.println("12. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String checkoutTitle = scanner.nextLine();
                    System.out.print("Enter borrower name: ");
                    String checkoutBorrower = scanner.nextLine();
                    library.checkoutBook(checkoutTitle, checkoutBorrower);
                    break;
                case 2:
                    System.out.print("Enter book title: ");
                    String returnTitle = scanner.nextLine();
                    System.out.print("Enter borrower name: ");
                    String returnBorrower = scanner.nextLine();
                    library.returnBook(returnTitle, returnBorrower);
                    break;
                case 3:
                    System.out.print("Enter book title: ");
                    String reserveTitle = scanner.nextLine();
                    System.out.print("Enter borrower name: ");
                    String reserveBorrower = scanner.nextLine();
                    library.reserveBook(reserveTitle, reserveBorrower);
                    break;
                case 4:
                    library.displayBooks(); // INCOMPLETE
                    break;
                case 5:
                    library.displayBorrowers();
                    break;
                case 6:
                    library.displayReservations();
                    break;
                case 7:
                    System.out.print("Enter the title of the new book: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter the author of the new book: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter the publication year of the new book: ");
                    String pubyear = scanner.nextLine();
                    library.addBook(title, author, pubyear);
                    System.out.println("New book registered: " + title + " by " + author);
                    break;
                case 8:
                	System.out.print("Enter new borrower name: ");
                    String newBorrowerName = scanner.nextLine();
                    library.registerBorrower(newBorrowerName);
                    break;
                case 9:
//                	System.out.print("Enter borrower name: ");
//                    String borrowerName = scanner.nextLine();
//                    library.feeManagement(borrowerName);
                    break;
                case 10:
//                	library.displayBookTree(); WALA PAAAA ND KO LAM PANO IDISPLAY YUNG TEEREEEE
                    break;
                case 11:
                	library.displayHistory();
                	break;
                case 12:
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
