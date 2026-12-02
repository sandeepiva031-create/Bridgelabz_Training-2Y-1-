package Assignment_Queue;

import java.util.*;

public class ZeroSumSubarrays {
    public static void findSubarrays(int[] arr) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (sum == 0) {
                System.out.println("Subarray found from index 0 to " + i);
            }

            if (map.containsKey(sum)) {
                ArrayList<Integer> list = map.get(sum);
                for (int startIndex : list) {
                    System.out.println("Subarray found from index " + (startIndex + 1) + " to " + i);
                }
            }

            map.putIfAbsent(sum, new ArrayList<>());
            map.get(sum).add(i);
        }
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        findSubarrays(arr);
    }
}