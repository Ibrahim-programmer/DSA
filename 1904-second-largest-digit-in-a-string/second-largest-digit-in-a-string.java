class Solution {
    public int secondHighest(String s) {
        int max = Integer.MIN_VALUE;
        int secondMax = -1;
        for(char i: s.toCharArray()){
            if(i >= '0' && i <= '9' ){
                int j = i - '0';
                if(j > max){
                    secondMax = max;
                    max = j;
                }
                if(j > secondMax && j != max){
                    secondMax = j;
                }
            
            }
        }
        if(secondMax == Integer.MIN_VALUE){
            return -1;
        }
        return secondMax;
    }
}