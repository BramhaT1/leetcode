package Google.Sprint1;

import java.util.Arrays;

public class MaxProductSubArray {

    public int maxProduct(int[] nums) {
     int arrayLength = nums.length;
     int leftProduct = 1;
     int rightProduct = 1;
     int ans = nums[0];

     for (int i = 0; i < arrayLength; i++) {
         if (leftProduct == 0) {
             leftProduct = 1;
         }
         if (rightProduct == 0) {
             rightProduct = 1;
         }

         // multiply from left side
         leftProduct = leftProduct * nums[i];

         // multiply from right side
         rightProduct = rightProduct * nums[arrayLength - 1 - i];

         ans = Math.max(Math.max(leftProduct, rightProduct), ans);
     }
     return ans;
    }

    public static void main(String[] args) {
        int[] nums = {2, 3, -2, 4};

        MaxProductSubArray solution = new MaxProductSubArray();
        int result = solution.maxProduct(nums);

        System.out.println("Input : " + Arrays.toString(nums));
        System.out.println("Output: " + result);
    }
}