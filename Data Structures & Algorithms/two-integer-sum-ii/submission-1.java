class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] res = new int[2];
        int left = 0;
        int right = numbers.length-1;
        int sum = 0;
        int idx = 0;
        while(left<right){
            sum = numbers[left] + numbers[right];
            if(sum>target){
                right-=1;
            }
            else if(sum<target){
                left+=1;
            }
            else{
                res[idx] = left+1;
                res[idx+1] = right+1;
                break;
            }
            
        }
        return res;

    }
}
