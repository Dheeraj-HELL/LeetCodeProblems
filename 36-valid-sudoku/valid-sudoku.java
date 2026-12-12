class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){
                if(board[i][j]=='.'){
                    continue;
                }else{
                    for(int k=0; k<board[0].length; k++){
                        if(board[i][k]==board[i][j] && k!=j){
                            return false;
                        }
                    }
                    for(int n=0; n<board[0].length; n++){
                        if(board[n][j]==board[i][j] && n!=i){
                            return false;
                        }
                    }
                    int startRow = (i / 3) * 3;
                    int startCol = (j / 3) * 3;
                    for (int r = startRow; r < startRow + 3; r++) {
                        for (int c = startCol; c < startCol + 3; c++) {
                            if (board[r][c] == board[i][j] && (r != i || c != j)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}