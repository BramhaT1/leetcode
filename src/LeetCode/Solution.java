package LeetCode;
import java.util.Arrays;


public class Solution {
    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";
    }
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();

        // If s1 is longer than s2, s2 cannot contain s1's permutation
        if (n1 > n2) return false;

        int[] s1Counts = new int[26];
        int[] windowCounts = new int[26];

        // 1. Fill the initial frequency counts for s1 and the first window of s2
        for (int i = 0; i < n1; i++) {
            s1Counts[s1.charAt(i) - 'a']++;
            windowCounts[s2.charAt(i) - 'a']++;
        }

        // 2. Slide the window across s2
        for (int i = 0; i < n2 - n1; i++) {
            // Check if current window matches s1
            if (Arrays.equals(s1Counts, windowCounts)) return true;

            // Move window: Remove the leftmost character, add the next rightmost
            windowCounts[s2.charAt(i) - 'a']--;           // Remove 'out' char
            windowCounts[s2.charAt(i + n1) - 'a']++;      // Add 'in' char
        }

        // 3. Check the very last window (since the loop stops just before it)
        return Arrays.equals(s1Counts, windowCounts);
    }
}