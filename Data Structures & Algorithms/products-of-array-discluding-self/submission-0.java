class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n =nums.length;
        int[] res = new int[n];

        int leftproduct = 1;
        for(int i = 0;i<n;i++){
            res[i] = leftproduct;
            leftproduct*=nums[i];
        } 
        int rightproduct =1;
        for(int j =n-1;j>=0;j--){
            res[j]*=rightproduct;
            rightproduct*=nums[j];
        }
        return res;
    }
}  
