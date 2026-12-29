class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals,(a,b) -> a[0] - b[0]);
        List<List<Integer>> al = new ArrayList<>();
        List<Integer> t = new ArrayList<>();
        t.add(intervals[0][0]);
        t.add(intervals[0][1]);
        al.add(t);
        int last = 0;
        for(int i = 1; i < n ; i++){
            if(al.get(last).get(1) >= intervals[i][0]){
                al.get(last).set(1,Math.max(intervals[i][1],al.get(last).get(1)));
            }
            else{
                al.add(new ArrayList<>(Arrays.asList(intervals[i][0], intervals[i][1])));
                last++;
            }
        }
        int mergedN = al.size();
        int[][] ans = new int[mergedN][2];
        for(int i = 0 ; i < mergedN; i++){
            ans[i][0] = al.get(i).get(0);
            ans[i][1] = al.get(i).get(1);
        }
        return ans;
    }
}