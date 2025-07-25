
import java.util.HashMap;
import java.util.Map;

public class MostCommonCharacter {
    /**
     * Find the most common character in str.
     * You could use a HashMap that maps a Character key to an Int value to represent how many times a Character has
     * been spotted.
     * @param str A String.
     * @return the most common character within str.
     */
  

    public char recurringChar(String str) {

        Map<Character, Integer> frequencyMap = new HashMap<>();
        char mostCommon = str.charAt(0);
        int maxCount = 0;

        for (char c : str.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);

            if (frequencyMap.get(c) > maxCount) {
                maxCount = frequencyMap.get(c);
                mostCommon = c;
            }
        }

        return mostCommon;
    }
}


