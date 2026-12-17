package Google_Interview_1_10;

import java.util.Set;
import java.util.HashSet;

public class containsDuplicates {
    public static void main(String[] args) {
        int[] nums = {1,2,3,1};
        boolean result = containsDup(nums);
        System.out.print(result);
    }

    public static boolean containsDup(int[] nums) {
        // using SET data-structure
        Set<Integer> obj = new HashSet<Integer>();
        for (int num : nums) {
            // if add() returns false: then the number is already present in the set!
            if (!obj.add(num)) {
                return true;
            }
        }
        return false;
    }
}
