class Solution {
    public int maxArea(int[] heights) {
        ArrayList<Integer> res = new ArrayList<>();
        int left =0;
        int right = heights.length-1;
        while(left<right){
            int area = (right-left)*(Math.min(heights[left],heights[right]));
            res.add(area);
            if(heights[left]<heights[right]){
                left++;
            }
            else{
                right--;
            }

        }
        return Collections.max(res);



    }
}
