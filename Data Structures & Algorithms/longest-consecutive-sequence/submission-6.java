class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int longest =0;
        for(int i = 0;i<nums.length;i++){
            seen.add(nums[i]);
        }
        for(int num : seen){
            if(!seen.contains(num-1)){
                int current = num;
                int length = 1;

                while(seen.contains(current + 1)){
                    current ++;
                    length++;
                }
                longest = Math.max(length,longest);
            }
            
            
            }
        return longest;
        }
    }

