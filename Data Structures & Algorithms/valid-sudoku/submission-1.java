class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String> myBoard = new HashSet<>();

        for(int row = 0;row<board.length;row++ ){
            for(int col = 0;col<board[row].length;col++){
                char num = board[row][col];
                if(board[row][col]!='.'){
                    if(!myBoard.add(num + "at row" + row) || !myBoard.add(num + "at col" + col) || !myBoard.add(num + "at grid" + row/3 + col/3)){
                        return false;
                    }
                }
            }
        } 
        return true;
    }
}
