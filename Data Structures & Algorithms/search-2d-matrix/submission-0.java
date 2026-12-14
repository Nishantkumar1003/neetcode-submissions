class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int sr =0;
        int er = matrix.length-1;
        while(sr<=er){
            int mid = sr+(er-sr)/2;
            if(matrix[mid][0]<=target && target <= matrix[mid][matrix[0].length-1]){
                int left = 0;
                int right = matrix[0].length-1;
                while(left<=right){
                    int m = left+(right-left)/2;
                    if(matrix[mid][m]==target){
                        return true;
                    }
                    if(matrix[mid][m]>target){
                        right=m-1;
                    }
                    else{
                        left = m+1;
                    }
                }
            }
            if(matrix[mid][0]> target){
                er = mid-1;
            }
            else{
                sr = mid+1;
            }
        }
        return false;
    }
}
