class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> dummy = new HashMap<>();
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            dummy.put(nums[i],i);
        }
        for(int j=0;j<nums.length;j++){
            int compliment = target - nums[j];
            if(dummy.containsKey(compliment) && dummy.get(compliment)!=j){
                int idx1 = j;
                int idx2 = dummy.get(compliment);
                return new int[]{Math.min(idx1,idx2),Math.max(idx1,idx2)};
            }
        }
    return new int[]{} ;
    }
}
