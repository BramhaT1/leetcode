package Google.Sprint1;

import java.util.Arrays;

public class MaxProductSubArray {

    public int maxProduct(int[] nums) {
     int arrayLength = nums.length;
    }

    public static void main(String[] args) {
        int[] nums = {2, 3, -2, 4};

        MaxProductSubArray solution = new MaxProductSubArray();
        int result = solution.maxProduct(nums);

        System.out.println("Input : " + Arrays.toString(nums));
        System.out.println("Output: " + result);
    }
}