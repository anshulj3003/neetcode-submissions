class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowIndex = potentialRow(matrix,target);
        if(rowIndex!=-1){
            return binarySearchRow(rowIndex,matrix,target);
        }
        else{
            return false;
        }
    }
    private int potentialRow(int[][] matrix, int target){
        int left = 0;
        int right = matrix.length-1;
        while(left<=right){
            int mid = left +(right-left)/2;
            if(matrix[mid][0]<=target && target <= matrix[mid][matrix[0].length -1]){
                return mid;
            }
            else if(matrix[mid][0]< target){
                left = mid +1;
            }
            else{
                right = mid -1;
            }
            
        }
        return -1;
    }
    private boolean binarySearchRow(int rowIndex,int[][] matrix, int target){
        int low = 0;
        int high = matrix[rowIndex].length-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(matrix[rowIndex][mid]==target){
                return true;
            }
            else if(matrix[rowIndex][mid]<target){
                low = mid+1;
            }
            else{
                high = mid -1;
            }
        }
        return false;
    }



}
