class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int K) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = grid[0].length;
        int m = grid.length;
        
        for(int i[] : grid){
            
            ArrayList<Integer> al = new ArrayList<>();
            for(Integer j:i){
                al.add(j);
            }
            ans.add(al);
        }
        for(int k = 1 ; k <= K ; k++){
        int last = 0;
        for(List<Integer> i : ans){
            i.add(0,last);
            last = i.get(n);
            i.remove(n);
        }
        ans.get(0).set(0,last);
        }
        return ans;
    }
}