package Google.Sprint1.Day1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MajorityElement2 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 1, 3, 2};

        MajorityElement2 solution = new MajorityElement2();
        List<Integer> result = solution.majorityElementTwo(nums);

        System.out.println("Input : " + Arrays.toString(nums));
        System.out.println("Output: " + result);
    }

    public List<Integer> majorityElementTwo(int[] nums) {
        List<Integer> result = new ArrayList<>();

        // your implementation here
        int candidate1 = 0, candidate2 = 0, count1 = 0, count2 = 0;

        // Step - 1: Identify the candidates
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == candidate1) {
                count1++;
            } else if (nums[i] == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = nums[i];
            } else if (count2 == 0) {
                candidate2 = nums[i];
            } else {
                count1--;
                count2--;
            }
        }

        // Step - 2: Reset the counters and find the actual number of occurrences of the shortlisted candidates
        count1 = 0;
        count2 = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == candidate1) {
                count1++;
            } else if (nums[i] == candidate2) {
                count2++;
            }
        }

        // Step - 3: Collect the results
        if (count1 > nums.length/3) result.add(candidate1);
        if (count2 > nums.length/3) result.add(candidate2);


        return result;
    }


}
