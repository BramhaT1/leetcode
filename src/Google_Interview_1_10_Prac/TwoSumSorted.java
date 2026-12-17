package Google_Interview_1_10_Prac;

public class TwoSumSorted {
    public static void main(String[] args) {
        int[] inputArr = {2,7,11,15};
        int target = 9;
        int[] result = twoSum(inputArr, target);
        System.out.println(result[0] + ", " + result[1]);
    }

    public static int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int currentSum = numbers[left] + numbers[right];
            if (currentSum == target) {
                // return the current indices
                return new int [] {left, right};
            } else if (currentSum < target) {
                left++;
            } else right--;
        }
        return new int[] {-1,-1};

    }
}
