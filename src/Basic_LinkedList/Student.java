package Basic_LinkedList;

public class Student {
    static class Node {
        int rollNo;
        String name;
        int age;
        char grade;
        Node next;

        Node(int rollNo, String name, int age, char grade) {
            this.rollNo = rollNo;
            this.name = name;
            this.age = age;
            this.grade = grade;
        }
    }

    Node head;

    public void addFirst(int rollNo, String name, int age, char grade) {
        Node newNode = new Node(rollNo, name, age, grade);
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int rollNo, String name, int age, char grade) {
        Node newNode = new Node(rollNo, name, age, grade);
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

    public void addAtPosition(int pos, int rollNo, String name, int age, char grade) {
        if (pos <= 1) {
            addFirst(rollNo, name, age, grade);
            return;
        }
        Node newNode = new Node(rollNo, name, age, grade);
        Node temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            addLast(rollNo, name, age, grade);
            return;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void deleteByRollNo(int rollNo) {
        if (head == null) return;
        if (head.rollNo == rollNo) {
            head = head.next;
            return;
        }
        Node temp = head;
        while (temp.next != null && temp.next.rollNo != rollNo) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    public void searchByRollNo(int rollNo) {
        Node temp = head;
        while (temp != null) {
            if (temp.rollNo == rollNo) {
                System.out.println("Found: " + temp.rollNo + " | " + temp.name + " | Age: " + temp.age + " | Grade: " + temp.grade);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Student not found");
    }

    public void updateGrade(int rollNo, char newGrade) {
        Node temp = head;
        while (temp != null) {
            if (temp.rollNo == rollNo) {
                temp.grade = newGrade;
                return;
            }
            temp = temp.next;
        }
    }

    public void displayAll() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.rollNo + " | " + temp.name + " | Age: " + temp.age + " | Grade: " + temp.grade);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Student list = new Student();
        list.addLast(101, "Sandeep", 20, 'A');
        list.addFirst(100, "Rohan", 19, 'B');
        list.addAtPosition(2, 102, "Priya", 20, 'A');
        list.displayAll();

        list.updateGrade(100, 'A');
        list.searchByRollNo(100);
        list.deleteByRollNo(102);
        System.out.println("After Deletion:");
        list.displayAll();
    }
}