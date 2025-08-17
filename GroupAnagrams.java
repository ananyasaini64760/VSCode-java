import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        Solution sol = new Solution();

        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result = sol.groupAnagrams(input);

        // Print the grouped anagrams
        for (List<String> group : result) {
            System.out.println(group);
        }
    }
}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String word : strs) {
            int[] countArr = new int[26];
            for (char c : word.toCharArray()) {
                countArr[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for (int k : countArr) {
                sb.append(k).append('#');
            }

            String key = sb.toString();
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(word);
        }
        return new ArrayList<>(map.values());
    }
}