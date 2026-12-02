package Assignment_Queue;

import java.util.LinkedList;

public class CustomHashMap {
    static class Node {
        String key;
        int value;

        Node(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    int size = 10;
    LinkedList<Node>[] buckets = new LinkedList[size];

    public CustomHashMap() {
        for (int i = 0; i < size; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    int getIndex(String key) {
        return Math.abs(key.hashCode()) % size;
    }

    public void put(String key, int value) {
        int index = getIndex(key);
        for (Node n : buckets[index]) {
            if (n.key.equals(key)) {
                n.value = value;
                return;
            }
        }
        buckets[index].add(new Node(key, value));
    }

    public int get(String key) {
        int index = getIndex(key);
        for (Node n : buckets[index]) {
            if (n.key.equals(key)) {
                return n.value;
            }
        }
        return -1;
    }

    public void remove(String key) {
        int index = getIndex(key);
        for (Node n : buckets[index]) {
            if (n.key.equals(key)) {
                buckets[index].remove(n);
                return;
            }
        }
    }

    public static void main(String[] args) {
        CustomHashMap map = new CustomHashMap();
        map.put("A", 10);
        map.put("B", 20);
        System.out.println(map.get("A"));
        map.remove("A");
        System.out.println(map.get("A"));
    }
}