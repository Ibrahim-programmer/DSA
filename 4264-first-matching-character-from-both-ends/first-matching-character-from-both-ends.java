class Solution {
    public int firstMatchingIndex(String s) {
        int i = 0;
        int n = s.length();
        for(; i <= n / 2 ; i ++){
            if(s.charAt(i) == s.charAt(n - i - 1)){     
                return i;
            }
        }
        return -1;
    }
}