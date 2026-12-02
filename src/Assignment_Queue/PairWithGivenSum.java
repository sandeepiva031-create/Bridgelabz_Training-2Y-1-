package Assignment_Queue;

import java.util.HashSet;

public class PairWithGivenSum {
    public static boolean hasPair(int[] arr, int target) {
        HashSet<Integer> visited = new HashSet<>();

        for (int num : arr) {
            int needed = target - num;
            if (visited.contains(needed)) {
                return true;
            }
            visited.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {0, -1, 2, -3, 1};
        int target = -2;
        System.out.println(hasPair(arr, target));
    }
}