package Google_Interview_1_10_Prac;

import java.util.Map;
import java.util.HashMap;

public class TwoSumPrac {
    public static void main(String[] args) {
        int[] inputArr = {2, 11, 5, 10, 7, 8};
        int target = 9;
        int[] result = twoSumIndices(inputArr, target);
        System.out.println(result[0] + "," + result[1]);
    }

    public static int[] twoSumIndices(int[] arr, int target) {
        Map<Integer, Integer> numToIndex = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = (target - arr[i]);
            if (numToIndex.containsKey(complement)) {
                return new int[]{
                        numToIndex.get(complement), i
                };
            } else {
                numToIndex.put(arr[i], i);
            }
        }
        return new int[] {};
    }
}