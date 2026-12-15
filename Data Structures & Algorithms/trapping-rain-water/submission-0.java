class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] maxLeft = new int[n];
        int[] maxRight = new int[n];
        int maxl = 0;
        int maxr = 0;
        int sum = 0;
        for(int i = 0;i<height.length;i++){
            maxl = Math.max(maxl, height[i]);
            maxLeft[i] = maxl;
        }
        for(int i = height.length-1;i>=0;i--){
            maxr = Math.max(maxr,height[i]);
            maxRight[i] = maxr;
        }
        for(int i = 0;i<height.length;i++){
            int minh = Math.min(maxLeft[i],maxRight[i]);
            if(minh-height[i]<0){
                continue;

            }
            else{
                sum+=minh - height[i];
            }
        }
    return sum;
    }
}
