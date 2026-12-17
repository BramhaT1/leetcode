package LeetCode;

import java.util.LinkedHashMap;
import java.util.Map;

public class WordCountEnhanced {
    public static void main(String[] args) {
        String inputStr = "  Google   is  hiring   strong engineers   in  2026.  ";

        Map<String, Integer> map = countWords(inputStr);

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static Map<String, Integer> countWords(String s) {
        Map<String, Integer> map = new LinkedHashMap<>();
        if (s == null || s.isEmpty()) return map;

        StringBuilder word = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                word.append(c);
            } else {
                if (!word.isEmpty()) {
                    String w = word.toString();
                    map.put(w, map.getOrDefault(w, 0) + 1);
                    word.setLength(0); // reset
                }
            }
        }

        // handle last word (important!)
        if (!word.isEmpty()) {
            String w = word.toString();
            map.put(w, map.getOrDefault(w, 0) + 1);
        }

        return map;
    }
}
