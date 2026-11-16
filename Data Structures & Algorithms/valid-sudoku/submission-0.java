class Solution {
    public boolean isValidSudoku(char[][] board) {
        if(!checkRow(board)) return false;
        if(!checkCol(board)) return false;
        if(!checkSquares(board)) return false;

        return true;
    }

    static boolean checkRow(char[][] board){
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j]=='.') continue;
                if(map.containsKey(board[i][j])) return false;
                map.put(board[i][j],0);
            }
            map.clear();
        }

        return true;
    }

    static boolean checkCol(char[][] board){
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[j][i]=='.') continue;
                if(map.containsKey(board[j][i])) return false;
                map.put(board[j][i],0);
            }
            map.clear();
        }

        return true;
    }

    static boolean checkSquares(char[][] board){
        Map<Character,Integer> map = new HashMap<>();
        for(int row=0; row<7; row+=3){
            for(int col=0; col<7; col+=3){
                for(int i=row; i<row+3; i++){
                    for(int j=col; j<col+3; j++){
                        if(board[i][j]=='.') continue;
                        if(map.containsKey(board[i][j])) return false;
                        map.put(board[i][j],0);
                    }
                }
                map.clear();
            }
        }

        return true;    
    }
}
