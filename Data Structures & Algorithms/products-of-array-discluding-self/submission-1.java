class Solution {
    public int[] productExceptSelf(int[] nums) {
    int n = nums.length;
    int[] leftProduct = new int[n];

    leftProduct[0] = 1;
    for(int i = 1;i<nums.length;i++){
        leftProduct[i] = leftProduct[i-1]*nums[i-1];
    }
    System.out.println(leftProduct);
    int rightProduct=1;
    for(int i = n-1;i>=0;i--){
        leftProduct[i] = rightProduct*leftProduct[i];
        rightProduct*=nums[i];
    }

    return leftProduct;
    }
}  



// [1,2,4,6]
// []
//