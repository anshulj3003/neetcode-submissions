class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer,Integer> intmap = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            int complement = target - nums[i];

            if(intmap.containsKey(complement)){
            return new int[] {intmap.get(complement),i};
            }

            intmap.put(nums[i],i);
        }
    return new int[]{};
    }
}
