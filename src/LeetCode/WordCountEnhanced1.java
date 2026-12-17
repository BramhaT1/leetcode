package LeetCode;

import java.util.Map;
import java.util.LinkedHashMap;

public class WordCountEnhanced1 {
    public static void main(String[] args) {
        String inputStr = "  Google   is  hiring   strong engineers   in  2026.  ";
        Map<String, Integer> map = countWords(inputStr);

        // iterate the map and get the results
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static Map<String, Integer> countWords(String inputStr) {
        Map<String, Integer> map = new LinkedHashMap<>();

        StringBuilder word = new StringBuilder();
        for (int i = 0; i < inputStr.length(); i++) {
            // pick one character at a time: check if it is letter or digit
            char c = inputStr.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                // keep appending: till we encounter anything apart from letter or digit
                word.append(c);
            } else //
                if (!word.isEmpty()) {
                    // convert word to String
                    String w = word.toString();
                    // place the word inside the map and move on
                    map.put(w, map.getOrDefault(w, 0) + 1);
                    // reset the word back to 0
                    word.setLength(0);
                }
        }

        // handle the last word: (Important)
        if (!word.isEmpty()) {
            String w = word.toString();
            map.put(w, map.getOrDefault(w, 0) + 1);
        }
        return map;
    }
}