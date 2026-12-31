class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        int[] dist = new int[n];
        for(int i = 0 ; i < n ; i++){
            dist[i] = Math.abs(arr[i] - x);
        }
        int i = 0 ; int j = 0;
        int closestI = -1, closestJ = -1;
        int sum = 0;
        int minSum = Integer.MAX_VALUE;
        for(; i < n ; i++){
            sum += dist[i];
            if(i - j + 1 ==  k){
                if(sum < minSum){
                    minSum = sum;
                    closestI = i;
                    closestJ = j;
                }
                sum -= dist[j++];
            }
        }
        List<Integer> al = new ArrayList<>();
        for(int l = closestJ ; l <= closestI; l++){
            al.add(arr[l]);
        }
        return al;
    }
}