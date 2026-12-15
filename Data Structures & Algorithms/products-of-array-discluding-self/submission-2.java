class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] leftProduct = new int[n];

        leftProduct[0] = 1;
        for(int i =1;i<nums.length;i++){
            leftProduct[i] = nums[i-1]*leftProduct[i-1];
        }
        int[] rightProduct =  new int[n];
         rightProduct[n-1] = 1;
        
        for(int i =nums.length-2;i>=0;i--){
            rightProduct[i] = rightProduct[i+1]*nums[i+1];
        }
        int[] answers = new int[n];
        for(int i =0; i <nums.length;i++){
            answers[i] = rightProduct[i]*leftProduct[i];
        }
    return answers;
    }
}  
