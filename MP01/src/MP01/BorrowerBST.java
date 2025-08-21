package MP01;

class BorrowerBST {
    class Node {
        Borrower borrower;
        Node left, right;

        public Node(Borrower borrower) {
            this.borrower = borrower;
            left = right = null;
        }
    }

    private Node root;

    public BorrowerBST() {
        root = null;
    }

    public void insert(Borrower borrower) {
        root = insertRec(root, borrower);
    }

    private Node insertRec(Node root, Borrower borrower) {
        if (root == null) {
            root = new Node(borrower);
            return root;
        }
        if (borrower.getName().compareTo(root.borrower.getName()) < 0)
            root.left = insertRec(root.left, borrower);
        else if (borrower.getName().compareTo(root.borrower.getName()) > 0)
            root.right = insertRec(root.right, borrower);
        return root;
    }

    public Borrower search(String title) {
        return searchRec(root, title);
    }

    private Borrower searchRec(Node root, String title) {
        if (root == null || root.borrower.getName().equalsIgnoreCase(title))
            return root != null ? root.borrower : null;
        if (title.compareToIgnoreCase(root.borrower.getName()) < 0)
            return searchRec(root.left, title);
        return searchRec(root.right, title);
    }

    public void display() {
        displayRec(root, "", false);
    }

    private void displayRec(Node root, String indent, boolean last) {
    	//jfdslfjd
    }
}
