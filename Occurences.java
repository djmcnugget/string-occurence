import java.util.HashMap;
import java.util.Scanner;

public class Occurences {

    public static void stringOccurences(String sentence) {
        HashMap<String, Integer> map = new HashMap<>();

        while (sentence.length() != 0) {
            int space = sentence.indexOf(" ");
            String word;

            if (space == -1) {
                word = sentence;
                sentence = ""; 
            } else {
                word = sentence.substring(0, space);
                sentence = sentence.substring(space + 1);
            }

            if (map.containsKey(word)) {
                int count = map.get(word);
                count++;
                map.put(word, count);
            } else {
                map.put(word, 1);
            }
        }

        for (String key : map.keySet()) {
            System.out.println(key + ": " + map.get(key));
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Give me a sentence: ");
        String sentence = input.nextLine();
        stringOccurences(sentence);
    }
}