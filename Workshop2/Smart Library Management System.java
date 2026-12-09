
class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

// Node for Singly Linked List
class BookNode {
    Book data;
    BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

// Node for Doubly Linked List
class HistoryNode {
    Book data;
    HistoryNode prev;
    HistoryNode next;

    public HistoryNode(Book data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class SmartLibraryManagement {

    // =====================================
    // TASK 1: REMOVE DUPLICATES IN SLL
    // =====================================

    public static BookNode removeDuplicates(BookNode head) {

        BookNode current = head;

        while (current != null && current.next != null) {

            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }

        return head;
    }

    // =====================================
    // TASK 2: RECURSIVE TITLE SEARCH
    // =====================================

    public static int searchByTitleRecursive(BookNode head, String query) {

        // Base Case
        if (head == null) {
            return 0;
        }

        int count = 0;

        // Case-insensitive search
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {

            System.out.println("Found: " + head.data);
            count = 1;
        }

        // Recursive call
        return count + searchByTitleRecursive(head.next, query);
    }

    // Display SLL
    public static void displayCatalog(BookNode head) {

        BookNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // =====================================
    // TASK 3: DOUBLY LINKED LIST
    // =====================================

    static class ReadingHistory {

        HistoryNode head;
        HistoryNode tail;

        // Add book at end
        public void addHistory(Book book) {

            HistoryNode newNode = new HistoryNode(book);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Remove book by ID
        public boolean removeHistory(int bookId) {

            HistoryNode temp = head;

            while (temp != null) {

                if (temp.data.bookId == bookId) {

                    // If node is head
                    if (temp == head) {
                        head = temp.next;
                    } else {
                        temp.prev.next = temp.next;
                    }

                    // If node is tail
                    if (temp == tail) {
                        tail = temp.prev;
                    } else {
                        temp.next.prev = temp.prev;
                    }

                    return true;
                }

                temp = temp.next;
            }

            return false;
        }

        // Display oldest to newest
        public void displayForward() {

            HistoryNode temp = head;

            System.out.print("History (Forward): ");

            while (temp != null) {

                System.out.print(temp.data);

                if (temp.next != null) {
                    System.out.print(" <-> ");
                }

                temp = temp.next;
            }

            System.out.println();
        }

        // Display newest to oldest
        public void displayBackward() {

            HistoryNode temp = tail;

            System.out.print("History (Backward): ");

            while (temp != null) {

                System.out.print(temp.data);

                if (temp.prev != null) {
                    System.out.print(" <-> ");
                }

                temp = temp.prev;
            }

            System.out.println();
        }
    }

    // =====================================
    // TASK 4: STACK USING LINKED LIST
    // =====================================

    static class ReturnStack {

        BookNode top;

        // PUSH
        public void returnBook(Book book) {

            BookNode newNode = new BookNode(book);

            newNode.next = top;
            top = newNode;
        }

        // POP
        public Book processReturn() {

            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }

            Book book = top.data;

            top = top.next;

            return book;
        }

        // PEEK
        public Book peekTopReturn() {

            if (top == null) {
                return null;
            }

            return top.data;
        }
    }

    // =====================================
    // TASK 5: QUEUE USING LINKED LIST
    // =====================================

    static class QueueNode {

        String studentName;
        QueueNode next;

        QueueNode(String studentName) {
            this.studentName = studentName;
            this.next = null;
        }
    }

    static class ReservationQueue {

        QueueNode front;
        QueueNode rear;

        // ENQUEUE
        public void joinWaitlist(String studentName) {

            QueueNode newNode = new QueueNode(studentName);

            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        // DEQUEUE
        public String allocateBook() {

            if (front == null) {
                return null;
            }

            String student = front.studentName;

            front = front.next;

            if (front == null) {
                rear = null;
            }

            return student;
        }

        // DISPLAY QUEUE
        public void displayWaitlist() {

            QueueNode temp = front;

            System.out.print("Current Waitlist: ");

            while (temp != null) {

                System.out.print(temp.studentName);

                if (temp.next != null) {
                    System.out.print(" -> ");
                }

                temp = temp.next;
            }

            System.out.println();
        }
    }

    // =====================================
    // MAIN METHOD
    // =====================================

    public static void main(String[] args) {

        // Create Books
        Book b1 = new Book(101, "Data Structures", "Mark", 400);
        Book b2 = new Book(101, "Data Structures", "Mark", 400);
        Book b3 = new Book(102, "Java Basics", "James", 300);
        Book b4 = new Book(103, "Python Guide", "Guido", 600);
        Book b5 = new Book(104, "Database Systems", "Raghu", 500);
        Book b6 = new Book(105, "Computer Networks", "Andrew", 700);

        // Create Singly Linked List
        BookNode head = new BookNode(b1);

        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);
        head.next.next.next.next.next = new BookNode(b6);

        // TASK 1
        System.out.println("TASK 1: REMOVE DUPLICATES");

        head = removeDuplicates(head);

        System.out.println("Unique Catalog:");
        displayCatalog(head);

        // TASK 2
        System.out.println("\nTASK 2: RECURSIVE SEARCH");

        System.out.println("Recursive Search Results for 'data':");

        int total = searchByTitleRecursive(head, "data");

        System.out.println("Total Matches Found: " + total);

        // TASK 3
        System.out.println("\nTASK 3: BROWSING HISTORY");

        ReadingHistory history = new ReadingHistory();

        history.addHistory(b1);
        history.addHistory(b3);
        history.addHistory(b5);

        history.removeHistory(102);

        history.displayForward();
        history.displayBackward();

        // TASK 4
        System.out.println("\nTASK 4: BOOK RETURN STACK");

        ReturnStack stack = new ReturnStack();

        stack.returnBook(b1);
        stack.returnBook(b4);
        stack.returnBook(b6);

        System.out.println("Top of Drop-Box: " + stack.peekTopReturn());

        System.out.println("Processed Return: " + stack.processReturn());

        System.out.println("Next Top of Drop-Box: " + stack.peekTopReturn());

        // TASK 5
        System.out.println("\nTASK 5: RESERVATION QUEUE");

        ReservationQueue queue = new ReservationQueue();

        queue.joinWaitlist("Aarav");
        queue.joinWaitlist("Priya");
        queue.joinWaitlist("Rohan");

        System.out.println("Allocated book to: " + queue.allocateBook());

        queue.displayWaitlist();
    }
}
