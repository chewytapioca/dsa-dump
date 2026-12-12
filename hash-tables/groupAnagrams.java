import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //Leetcode #49 Group Anagrams 
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> result = new ArrayList<>();

        // Process one original word at a time.
        for (String s : strs) {
            // Start with 26 zero counts, one for each letter from a to z.
            int[] counts = new int[26];

            // Look at each character in this word.
            for (int i = 0; i < s.length(); i++) {
                // Turn the letter into its index, so 'a' is 0 and 'b' is 1.
                int index = s.charAt(i) - 'a';

                // Add one to the count for that letter.
                counts[index]++;
            }

            // Turn the counts into a string so matching counts make equal map keys.
            String key = Arrays.toString(counts);

            // Check whether this letter-count pattern is new.
            if (!map.containsKey(key)) {
                // Create an empty group for this pattern the first time we see it.
                map.put(key, new ArrayList<>());
            }

            // Find the group by its key and add the original word, not the key.
            map.get(key).add(s);
        }

        // Loop over the map's values, which are whole groups of words.
        for (List<String> group : map.values()) {
            // Add this whole group to the result.
            result.add(group);
        }

        // Return the groups without their keys.
        return result;
    }
}