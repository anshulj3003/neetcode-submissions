class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> intmap = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            int compli = target - nums[i];
            if(intmap.containsKey(compli)){
                return new int[]{intmap.get(compli),i
                };
            }
            intmap.put(nums[i],i);


        }
    return new int[2];
    }
}
