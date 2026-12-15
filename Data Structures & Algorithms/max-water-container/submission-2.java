class Solution {
    public int maxArea(int[] heights) {
     int left = 0;
     int right = heights.length-1;
     int maxArea = 0;

     while(left<right){
        int current = Math.min(heights[left],heights[right]);
        int areaCurrent = current *(right-left);
        maxArea = Math.max(areaCurrent,maxArea);

        if(heights[left]<heights[right]){
            left++;
        }
        else{
            right--;
        }


     }   
     return maxArea;
    }
}
