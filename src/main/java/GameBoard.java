public interface GameBoard {
    void reset();
    boolean isCellEmpty(int row, int col);
    void placeMark(int row, int col, char symbol) throws InvalidMoveException;
    boolean checkWin(char symbol);
    boolean isFull();
}