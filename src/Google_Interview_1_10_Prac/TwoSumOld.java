package Google_Interview_1_10_Prac;

import java.util.Map;
import java.util.HashMap;

public class TwoSumOld {
    public static void main(String[] args) {
        int[] arr = {2, 11, 5, 10, 7, 8};
        int target = 9;
        int[] result = twoSumIndices(arr, target);
        System.out.println(result[0] + ", " + result[1]);
    }

    /*public static int[] twoSumIndices(int[] arr, int target) {
        int[] result = new int[2];
        Map<Integer, Integer> mapObj = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            if (!mapObj.containsKey(target - arr[i])) {
                mapObj.put(arr[i], i);
            } else {
                result[1] = i;
                result[0] = mapObj.get(target - arr[i]);
            }
        }

        return result;
    }*/

    public static int[] twoSumIndices(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // 1. Check if the "partner" number was already seen
            if (map.containsKey(complement)) {
                // 2. Return immediately! No need to finish the loop.
                return new int[] {
                        map.get(complement), i
                };
            }

            // 3. Store current number and its index for future lookups
            map.put(nums[i], i);
        }

        // Return empty if no solution is found (though LeetCode says there's always one)
        return new int[] {};
    }









}
