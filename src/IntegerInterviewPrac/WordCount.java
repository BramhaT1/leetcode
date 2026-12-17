package IntegerInterviewPrac;

import java.util.LinkedHashMap;
import java.util.Map;

public class WordCount {
    public static void main(String[] args) {

        String input = "Ankan Ankan is is a very good good java java java-developer developer.";
        Map<String, Integer> map = countWords(input);

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static Map<String, Integer> countWords(String inputStr) {
        if (inputStr == null) return new LinkedHashMap<>();
        Map<String, Integer> map = new LinkedHashMap<>();
        StringBuilder word = new StringBuilder();
        for (int i = 0; i < inputStr.length(); i++) {
            char c = inputStr.charAt(i);
            if (Character.isLetterOrDigit(c) || c == '-') {
                word.append(Character.toLowerCase(c));
            } else if (!word.isEmpty()) {
                String w = word.toString();
                map.put(w, map.getOrDefault(w, 0) + 1);
                // reset word length
                word.setLength(0);
            }
        }
        // handle the last word
        if (!word.isEmpty()) {
            String w = word.toString();
            map.put(w, map.getOrDefault(w, 0) + 1);
        }

        return map;
    }
}
