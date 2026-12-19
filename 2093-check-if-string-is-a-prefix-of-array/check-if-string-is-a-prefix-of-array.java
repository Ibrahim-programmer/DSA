class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // int i = 0;
        int strLength = s.length();
        StringBuffer sb = new StringBuffer();
        for(String i:words){
            sb.append(i);
            // System.out.println(sb.toString());
            if(sb.toString().equals(s)){
                return true;
            }
            if(sb.length() > strLength){
                return false;
            }
        }
        return false;
    }
}