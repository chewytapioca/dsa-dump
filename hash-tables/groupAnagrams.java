import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class groupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>(); 
        for(String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars); //sort this character array
            String word = new String(chars);
            if(!map.containsKey(word)) {
                map.put(word, new ArrayList<>());
            }
            map.get(word).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
