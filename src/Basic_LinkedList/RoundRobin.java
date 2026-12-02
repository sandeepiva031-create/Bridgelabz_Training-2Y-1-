package Basic_LinkedList;

public class RoundRobin {
    static class Node {
        int pid;
        int burstTime;
        int remainingTime;
        int priority;
        int waitingTime;
        int turnAroundTime;
        Node next;

        Node(int pid, int burstTime, int priority) {
            this.pid = pid;
            this.burstTime = burstTime;
            this.remainingTime = burstTime;
            this.priority = priority;
        }
    }

    Node head;
    Node tail;

    public void addProcess(int pid, int burstTime, int priority) {
        Node newNode = new Node(pid, burstTime, priority);
        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        tail.next = head;
    }

    public void removeProcess(int pid) {
        if (head == null) return;
        Node curr = head, prev = tail;

        do {
            if (curr.pid == pid) {
                if (head == tail) {
                    head = tail = null;
                } else {
                    if (curr == head) head = head.next;
                    if (curr == tail) tail = prev;
                    prev.next = curr.next;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
    }

    public void displayQueue() {
        if (head == null) {
            System.out.println("Queue is empty");
            return;
        }
        Node temp = head;
        do {
            System.out.print("[P" + temp.pid + " Rem:" + temp.remainingTime + "] -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(head)");
    }

    public void simulate(int quantum) {
        if (head == null) return;

        int currentTime = 0;
        int totalWT = 0, totalTAT = 0, count = 0;

        Node temp = head;
        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        Node curr = head;
        while (head != null) {
            Node nextNode = curr.next;

            if (curr.remainingTime > quantum) {
                curr.remainingTime -= quantum;
                currentTime += quantum;
            } else {
                currentTime += curr.remainingTime;
                curr.remainingTime = 0;
                curr.turnAroundTime = currentTime;
                curr.waitingTime = curr.turnAroundTime - curr.burstTime;

                totalWT += curr.waitingTime;
                totalTAT += curr.turnAroundTime;

                int completedPid = curr.pid;
                removeProcess(completedPid);
                if (head == null) break;
            }

            displayQueue();
            curr = (head == null) ? null : nextNode;
        }

        System.out.println("Average Waiting Time: " + (double) totalWT / count);
        System.out.println("Average Turn-Around Time: " + (double) totalTAT / count);
    }

    public static void main(String[] args) {
        RoundRobin rr = new RoundRobin();
        rr.addProcess(1, 10, 1);
        rr.addProcess(2, 5, 2);
        rr.addProcess(3, 8, 1);

        rr.simulate(3);
    }
}