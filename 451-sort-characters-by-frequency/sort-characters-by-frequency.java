class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer> freq = new HashMap<>();
        for(char i: s.toCharArray()){
            freq.put(i,freq.getOrDefault(i,0) + 1);
        }
        PriorityQueue<Map.Entry<Character, Integer>> pq =
    new PriorityQueue<>((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        pq.addAll(freq.entrySet());
        StringBuffer sb = new StringBuffer();
        while(!pq.isEmpty()){
            Map.Entry<Character,Integer> mp = pq.poll();
            char ch = mp.getKey();
            int val = mp.getValue();

            while(val-- > 0){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}