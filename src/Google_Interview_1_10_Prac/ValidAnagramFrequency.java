package Google_Interview_1_10_Prac;

public class ValidAnagramFrequency {
    public static void main(String[] args) {
        String s1 = "abcd";
        String s2 = "dcab";
        boolean result = isAnagram(s1, s2);
        System.out.println(result);
    }

    public static boolean isAnagram(String s1, String s2) {
        if (s1 == null || s2 == null) return false;
        s1 = s1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        s2 = s2.replaceAll("[^a-zA-Z]", "").toLowerCase();
        if (s1.length() != s2.length()) return false;
        int[] charCount = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            charCount[s1.charAt(i) - 'a']++;
            charCount[s2.charAt(i) - 'a']--;
        }

        for (int count : charCount) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}
