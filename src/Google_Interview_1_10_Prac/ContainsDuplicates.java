package Google_Interview_1_10_Prac;

import java.util.Set;
import java.util.HashSet;

public class ContainsDuplicates {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        boolean result = containsDup(nums);
        System.out.println(result);


    }
    public static boolean containsDup(int[] nums) {
        Set<Integer> set;
        set = new HashSet<Integer>();
        for (int num : nums) {
            if (!set.add(num)) {
                // which means - the element is already present inside the set
                // add() - returns boolean: if element is added
                return true;
            }
        }
        return false;
    }
}