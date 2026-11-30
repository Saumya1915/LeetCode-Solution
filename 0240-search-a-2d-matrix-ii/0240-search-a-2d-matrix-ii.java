class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int start=0;
        int end=matrix[0].length-1;
        int row=matrix.length;
        int col=matrix[0].length;
        while(start>=0 && start<row && end>=0 && end<col){
            
            if(matrix[start][end]==target){
                return true;
            }
            else if(matrix[start][end]>target){
                end--;
            }
            else{
                start++;
            }
        }
        return false;

        
        
    }
}