class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long prefix[] = new long[n];
        long sufix[] = new long[n];
        prefix[0] = nums[0];
        for(int i = 1 ; i< n ; i++){
            prefix[i] = prefix[i - 1] + nums[i];
        } 
        sufix[n - 1] = nums[n - 1];
        for(int i = n - 2 ; i >= 0 ; i--){
            sufix[i] = sufix[i + 1] + nums[i];
        }
        long minAvg = Integer.MAX_VALUE;
        int minAvgIndex = 0;
        for(int i = 0 ; i < n ; i++){
            long avg1 =prefix[i] / ( i + 1);
            long avg2 = 0;
            if(i != n - 1)
                avg2 = (sufix[i] - nums[i]) /  (n - i - 1);
            long abs = Math.abs(avg1 - avg2);
            if(abs < minAvg){
                minAvg = abs;
                minAvgIndex = i;
            }
        }
        return minAvgIndex;
    }
}