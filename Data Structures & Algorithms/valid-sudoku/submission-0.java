class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int row=0;row<9;row++){
            for(int col=0;col<9;col++){
                if(board[row][col] == '.') continue;
                char dig = board[row][col];
                for(int i=0;i<9;i++){
                if(i != col && board[row][i] == dig){
                    return false;
                }
                }
                for(int j=0;j<9;j++){
                if(j != row && board[j][col] == dig){
                    return false;
                }
                }
                int srow = (row/3)*3;
                int scol = (col/3)*3;
                for(int i=srow;i<srow+3;i++){
                    for(int j=scol;j<scol+3;j++){
                        if((i!=row||j!=col) && dig == board[i][j]){
                            return false;
                        }
                    }
                }

            }
        }
        return true;
    }
}
