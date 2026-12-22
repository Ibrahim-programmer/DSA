class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> st = new PriorityQueue<>();
        for(int i:nums){
            st.add(i);
            if(st.size() > k){
                st.remove();
            }
        }
        return st.peek();
    }
}