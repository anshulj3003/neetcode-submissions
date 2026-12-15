class Solution {
    public int jump(int[] nums) {
      if(nums.length<2){
        return 0;
      }  
      int right = 0;
      int jumps = 0;
      int farthest = 0;
      for(int left =0; left<nums.length-1;left++){
        farthest = Math.max(left+nums[left],farthest);
        if(left==right){
            jumps+=1;
            right = farthest;
        }

      }  
      return jumps;
    }
}
