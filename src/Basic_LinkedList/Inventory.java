package Basic_LinkedList;

public class Inventory {
    static class Node {
        String name;
        int id;
        int quantity;
        double price;
        Node next;

        Node(String name, int id, int quantity, double price) {
            this.name = name;
            this.id = id;
            this.quantity = quantity;
            this.price = price;
        }
    }

    Node head;

    public void addFirst(String name, int id, int quantity, double price) {
        Node newNode = new Node(name, id, quantity, price);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(String name, int id, int quantity, double price) {
        Node newNode = new Node(name, id, quantity, price);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void addAtPosition(int pos, String name, int id, int quantity, double price) {
        if (pos <= 1 || head == null) {
            addFirst(name, id, quantity, price);
            return;
        }
        Node newNode = new Node(name, id, quantity, price);
        Node temp = head;
        for (int i = 1; i < pos - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void removeById(int id) {
        if (head == null) return;
        if (head.id == id) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    public void updateQuantity(int id, int newQty) {
        Node temp = head;
        while (temp != null) {
            if (temp.id == id) {
                temp.quantity = newQty;
                return;
            }
            temp = temp.next;
        }
    }

    public void search(String key) {
        Node temp = head;
        while (temp != null) {
            if (String.valueOf(temp.id).equals(key) || temp.name.equalsIgnoreCase(key)) {
                System.out.println("Found: " + temp.id + " | " + temp.name + " | Qty: " + temp.quantity + " | Price: " + temp.price);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Item not found");
    }

    public double totalValue() {
        double total = 0;
        Node temp = head;
        while (temp != null) {
            total += temp.price * temp.quantity;
            temp = temp.next;
        }
        return total;
    }

    public void sortByPrice(boolean ascending) {
        head = mergeSort(head, ascending);
    }

    private Node mergeSort(Node h, boolean ascending) {
        if (h == null || h.next == null) return h;
        Node mid = getMiddle(h);
        Node nextOfMid = mid.next;
        mid.next = null;

        Node left = mergeSort(h, ascending);
        Node right = mergeSort(nextOfMid, ascending);

        return merge(left, right, ascending);
    }

    private Node merge(Node a, Node b, boolean ascending) {
        if (a == null) return b;
        if (b == null) return a;

        boolean condition = ascending ? (a.price <= b.price) : (a.price >= b.price);
        Node result;
        if (condition) {
            result = a;
            result.next = merge(a.next, b, ascending);
        } else {
            result = b;
            result.next = merge(a, b.next, ascending);
        }
        return result;
    }

    private Node getMiddle(Node h) {
        Node slow = h, fast = h.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.id + " | " + temp.name + " | Qty: " + temp.quantity + " | Price: " + temp.price);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.addLast("Laptop", 101, 5, 50000);
        inv.addLast("Mouse", 102, 20, 500);
        inv.addFirst("Keyboard", 103, 10, 1200);

        inv.display();
        System.out.println("Total Value: " + inv.totalValue());
        inv.sortByPrice(true);
        System.out.println("Sorted by Price:");
        inv.display();
    }
}