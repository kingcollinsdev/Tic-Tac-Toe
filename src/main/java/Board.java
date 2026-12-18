public class Board implements GameBoard {

    public Board () {
        reset();
    }
    private char[][] grid = new char[3][3];

    public void reset() {
        for(int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid[row][col] = '-';
            }
        }
    }

    public boolean isCellEmpty(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col <3 && grid[row][col] == '-';
    }

    public void placeMark(int row, int col, char symbol) throws
            InvalidMoveException{
        if (!isCellEmpty(row, col)) {
            throw new InvalidMoveException("Invalid or occupied square!");
        }
        grid[row][col] = symbol;



    }

    public boolean isFull() {
        for(int row = 0; row < 3; row ++) {
            for (int col = 0; col < 3; col ++) {
                if(grid[row][col] == '-') {
                    return false;
                }

            }
        }
        return true;
    }

    public boolean checkWin(char symbol) {
        for (int i = 0; i < 3; i++) {
            if (grid[i][0] == symbol && grid[i][1] == symbol && grid[i][2] == symbol) {
                return true;
            }
            if (grid[0][i] == symbol && grid[1][i] == symbol && grid[2][i] == symbol) {
                return true;
            }
        }
        if (grid[0][0] == symbol && grid[1][1] == symbol && grid[2][2] == symbol) {
            return true;
        }
        if (grid[0][2] == symbol && grid[1][1] == symbol && grid[2][0] == symbol) {
            return true;
        }
        return false;
    }

    public void setCell(int row, int col, char symbol) {
        grid[row][col] = symbol;
    }

}
