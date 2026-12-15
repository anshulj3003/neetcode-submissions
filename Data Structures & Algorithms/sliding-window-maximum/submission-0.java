class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int n = nums.length;
        int[] res = new int[n-k+1];
        int resIdx = 0;
        for(int right = 0;right<nums.length;right++){
            if(!dq.isEmpty() && (dq.peekFirst() <= right-k)){
                dq.pollFirst();
            }

            while(!dq.isEmpty() && nums[dq.peekLast()]<nums[right]){
                dq.pollLast();
            }
            dq.offerLast(right);
            if(right >= k-1){
                res[resIdx] = nums[dq.peekFirst()];
                resIdx++; 
            }


        }
        return res;
    }
}
