class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int numberOfColumns = matrix[0].length ;
        for (int i = 0 ; i < matrix.length ; i++){
        

            if(matrix[i][0] <= target && matrix[i][numberOfColumns - 1] >= target){
                if(binarySearch(matrix[i], target) == true) return true;
                else if(matrix[i][numberOfColumns - 1] > target) return false;
            }
            
        }
        return false;
        
    }

    private boolean binarySearch(int[] nums , int target){
        int l = 0;
        int r = nums.length - 1;

        while (l <= r){
            int m = l + (r - l) / 2;

            if (nums[m] > target){
                r = m -1;
            }else if (nums [m] < target){
                l = m + 1;
            }else {
                return true;
            }
        }
        return false;
    }
}
