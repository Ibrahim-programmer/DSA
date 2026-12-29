
import java.util.*;

class Solution {

    public int CompareStrings(String s, String j) {

        int len = Math.min(s.length(), j.length());

        for (int i = 0; i < len; i++) {
            if (s.charAt(i) < j.charAt(i)) return -1;
            if (s.charAt(i) > j.charAt(i)) return 1;
        }

        return Integer.compare(s.length(), j.length());
    }

    public String getMax(HashMap<String, Integer> freq) {

        String key = "";
        int max = 0;

        for (String i : freq.keySet()) {

            if (freq.get(i) > max ||
                (freq.get(i) == max &&
                 (key.equals("") || CompareStrings(i, key) < 0))) {

                key = i;
                max = freq.get(i);
            }
        }

        return key;
    }

    public List<String> topKFrequent(String[] words, int k) {

        List<String> ans = new ArrayList<>();

        HashMap<String, Integer> freq = new HashMap<>();

        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        for (int i = 0; i < k; i++) {

            String firstMax = getMax(freq);

            ans.add(firstMax);

            freq.remove(firstMax);
        }

        return ans;
    }
}
