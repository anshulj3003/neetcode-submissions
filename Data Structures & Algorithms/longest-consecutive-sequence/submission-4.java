class Solution {
    public int longestConsecutive(int[] nums) {
      ArrayList<Integer> dummy = new ArrayList<>();
      if(nums.length==1){
        return 1;
      }
      if (nums.length == 0) return 0;
      for(int n: nums){
        dummy.add(n);
      } 
      Collections.sort(dummy);
      int max = 1;
      int count = 1;
      for(int i =0;i<dummy.size()-1;i++){
        if(dummy.get(i)==dummy.get(i+1)-1){
            count+=1;
            max = Math.max(count,max);
            System.out.println(max);
        }
        else if(dummy.get(i)==dummy.get(i+1)){
            continue;
        }
        else{
            count = 1;
        }
      }
      return max;     
    }
}
