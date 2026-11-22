package Assignment;

import java.util.LinkedList;

public class SimpleHashMap {
    static class Node {
        String key;
        int value;

        Node(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private int size = 10;
    private LinkedList<Node>[] buckets;

    @SuppressWarnings("unchecked")
    public SimpleHashMap() {
        buckets = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    private int getIndex(String key) {
        return Math.abs(key.hashCode()) % size;
    }

    public void put(String key, int value) {
        int index = getIndex(key);
        for (Node node : buckets[index]) {
            if (node.key.equals(key)) {
                node.value = value;
                return;
            }
        }
        buckets[index].add(new Node(key, value));
    }

    public Integer get(String key) {
        int index = getIndex(key);
        for (Node node : buckets[index]) {
            if (node.key.equals(key)) {
                return node.value;
            }
        }
        return null;
    }

    public void remove(String key) {
        int index = getIndex(key);
        buckets[index].removeIf(node -> node.key.equals(key));
    }

    public static void main(String[] args) {
        SimpleHashMap map = new SimpleHashMap();
        map.put("Rahul", 21);
        map.put("Amit", 25);
        System.out.println(map.get("Rahul"));
        map.remove("Amit");
        System.out.println(map.get("Amit"));
    }
}