package MP01;

class BookBST {
    class Node {
        Book book;
        Node left, right;

        public Node(Book book) {
            this.book = book;
            left = right = null;
        }
    }

    private Node root;

    public BookBST() {
        root = null;
    }

    public void insert(Book book) {
        root = insertRec(root, book);
    }

    private Node insertRec(Node root, Book book) {
        if (root == null) {
            root = new Node(book);
            return root;
        }
        if (book.getTitle().compareTo(root.book.getTitle()) < 0)
            root.left = insertRec(root.left, book);
        else if (book.getTitle().compareTo(root.book.getTitle()) > 0)
            root.right = insertRec(root.right, book);
        return root;
    }

    public Book search(String title) {
        return searchRec(root, title);
    }

    private Book searchRec(Node root, String title) {
        if (root == null || root.book.getTitle().equalsIgnoreCase(title))
            return root != null ? root.book : null;
        if (title.compareToIgnoreCase(root.book.getTitle()) < 0)
            return searchRec(root.left, title);
        return searchRec(root.right, title);
    }

    public void display() {
        displayRec(root, "", false);
    }

    private void displayRec(Node root, String indent, boolean last) {
        if (root != null) {
            // help
        }
    }
}
