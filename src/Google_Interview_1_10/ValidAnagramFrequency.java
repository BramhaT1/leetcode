package Google_Interview_1_10;

public class ValidAnagramFrequency {
    public static void main(String[] args) {
        String s1 = "Listen";
        String s2 = "Silent";

        System.out.println(isAnagram(s1,s2));
    }

    public static boolean isAnagram(String s1, String s2) {

        s1 = s1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        s2 = s2.replaceAll("[^a-zA-Z]", "").toLowerCase();

        if (s1.length() != s2.length()) return false;

        // initialize a charCount array with 26 buckets.

        int[] charCount = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            charCount[s1.charAt(i) - 'a']++;
            charCount[s2.charAt(i) - 'a']--;
        }

        // check if any buckets contains non-zero elements
        for (int count : charCount) {
            if (count != 0) return false;
        }
        return true;
    }

}
