class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> compliMap = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            int compliment = target - nums[i];
            if(compliMap.containsKey(compliment)){
                return new int[]{compliMap.get(compliment),i};
            }
            compliMap.put(nums[i],i);
        }
    return null;
    }
}
