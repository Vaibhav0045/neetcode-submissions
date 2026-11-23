class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j]=='.') continue;
                if(!isSafe(i, j, board[i][j], board)) return false;
            }
        }

        return true;
    }

    boolean isSafe(int row, int col, char val, char[][] board){
        for(int i=0; i<9; i++){
            if(board[i][col]==val && i!=row) return false;
            if(board[row][i]==val && i!=col) return false;
        }

        int sr = (row/3)*3;
        int sc = (col/3)*3;

        for(int r=sr; r<sr+3; r++){
            for(int c=sc; c<sc+3; c++){
                if(board[r][c]==val && r!=row && c!=col) return false;
            }
        }

        return true;
    }
}
