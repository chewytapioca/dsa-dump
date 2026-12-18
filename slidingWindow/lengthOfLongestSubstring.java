package slidingWindow;

import java.util.HashSet;
import java.util.Set;

public class lengthOfLongestSubstring {
    class Solution {
    
    public int lengthOfLongestSubstring(String s) {
        Set<Character> window = new HashSet<>();
        int left = 0;
        int longest = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            while (window.contains(current)) {
                window.remove(s.charAt(left));
                left++;
            }

            window.add(current);
            longest = Math.max(longest, right - left + 1);
        }

        return longest;
    } // time complexity = O(n), Space complexity = O(min(n, m)) where n is the length of the string and m is the size of the character set. 
    }
}
