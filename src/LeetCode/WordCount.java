package LeetCode;

import java.util.LinkedHashMap;
import java.util.Map;

public class WordCount {
    public static void main(String[] args) {
        String inputStr = "  Google   is  hiring   strong engineers   in  2026.  ";

        String[] words = inputStr.trim().split("\\s");
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        for (String word : words) {
            word = word.replaceAll("\\p{Punct}", "");
            if (! word.isEmpty()) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }

        // print the map object
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
