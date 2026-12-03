class Solution {
    public boolean isValid(char[][] board,int x,int y,char num){
        for(int i=0;i<9;i++){
            if(board[x][i]==num){
                return false;
            }
        }
        for(int i=0;i<9;i++){
            if(board[i][y]==num){
                return false;
            }
        }
        int row=(x/3)*3;
        int col=(y/3)*3;
        for(int i=row;i<row+3;i++){
            for(int j=col;j<col+3;j++){
                if(board[i][j]==num){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean solve(char[][] board){
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.'){
                    for(char num='1';num<='9';num++){
                        if(isValid(board,i,j,num)){
                            board[i][j]=num;
                            if(solve(board)){
                                return true;
                            }
                            board[i][j]='.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public void solveSudoku(char[][] board) {
        solve(board);
    }
}