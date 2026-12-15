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
                return new int[]{j,dummy.get(compliment)};
            }
        }
    return new int[]{} ;
    }
}
