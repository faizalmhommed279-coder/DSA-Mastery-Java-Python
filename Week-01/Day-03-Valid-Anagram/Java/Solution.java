import java.util.HashMap;

class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> frequency = new HashMap<>();

        for (char c : s.toCharArray()) {

            if (frequency.containsKey(c)) {
                frequency.put(c, frequency.get(c) + 1);
            } else {
                frequency.put(c, 1);
            }
        }

        for (char c : t.toCharArray()) {

            if (!frequency.containsKey(c)) {
                return false;
            }

            if (frequency.get(c) == 0) {
                return false;
            }

            frequency.put(c, frequency.get(c) - 1);
        }

        return true;
    }
}