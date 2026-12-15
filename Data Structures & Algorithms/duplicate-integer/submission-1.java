class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> dummy = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(dummy.contains(nums[i])){
                return true;
            }
            else{
                dummy.add(nums[i]);
            }
        }
    return false;
    }
}