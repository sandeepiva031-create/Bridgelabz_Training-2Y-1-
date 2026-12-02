package Basic_LinkedList;

public class Library {
    static class Node {
        String title;
        String author;
        String genre;
        int bookId;
        boolean isAvailable;
        Node next;
        Node prev;

        Node(String title, String author, String genre, int bookId, boolean isAvailable) {
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.bookId = bookId;
            this.isAvailable = isAvailable;
        }
    }

    Node head;
    Node tail;

    public void addFirst(String title, String author, String genre, int id, boolean status) {
        Node newNode = new Node(title, author, genre, id, status);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public void addLast(String title, String author, String genre, int id, boolean status) {
        Node newNode = new Node(title, author, genre, id, status);
        if (tail == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void addAtPosition(int pos, String title, String author, String genre, int id, boolean status) {
        if (pos <= 1 || head == null) {
            addFirst(title, author, genre, id, status);
            return;
        }
        Node temp = head;
        for (int i = 1; i < pos - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        if (temp.next == null) {
            addLast(title, author, genre, id, status);
            return;
        }
        Node newNode = new Node(title, author, genre, id, status);
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }

    public void removeById(int id) {
        Node temp = head;
        while (temp != null && temp.bookId != id) {
            temp = temp.next;
        }
        if (temp == null) return;

        if (temp == head && temp == tail) {
            head = tail = null;
        } else if (temp == head) {
            head = head.next;
            head.prev = null;
        } else if (temp == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }

    public void search(String query) {
        Node temp = head;
        while (temp != null) {
            if (temp.title.equalsIgnoreCase(query) || temp.author.equalsIgnoreCase(query)) {
                System.out.println(temp.bookId + " | " + temp.title + " by " + temp.author + " | Available: " + temp.isAvailable);
            }
            temp = temp.next;
        }
    }

    public void updateStatus(int id, boolean status) {
        Node temp = head;
        while (temp != null) {
            if (temp.bookId == id) {
                temp.isAvailable = status;
                return;
            }
            temp = temp.next;
        }
    }

    public void displayForward() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.bookId + " | " + temp.title + " | " + temp.author + " | " + temp.genre + " | Available: " + temp.isAvailable);
            temp = temp.next;
        }
    }

    public void displayReverse() {
        Node temp = tail;
        while (temp != null) {
            System.out.println(temp.bookId + " | " + temp.title + " | " + temp.author + " | " + temp.genre + " | Available: " + temp.isAvailable);
            temp = temp.prev;
        }
    }

    public int countBooks() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Library lib = new Library();
        lib.addLast("Clean Code", "Robert Martin", "Programming", 1, true);
        lib.addFirst("Atomic Habits", "James Clear", "Self-Help", 2, true);
        lib.displayForward();
        System.out.println("Total Books: " + lib.countBooks());
        lib.updateStatus(1, false);
        System.out.println("Reverse:");
        lib.displayReverse();
    }
}