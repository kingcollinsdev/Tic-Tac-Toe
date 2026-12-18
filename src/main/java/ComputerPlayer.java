public class ComputerPlayer extends Player {
    public ComputerPlayer(String name, char symbol) {
        super(name, symbol);
    }

    @Override
    public int[] getMove(Board board) {

        int[] win = findMove(board, 'O');
        if (win != null) return win;


        int[] block = findMove(board, 'X');
        if (block != null) return block;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board.isCellEmpty(r, c)) return new int[]{r, c};
            }
        }
        return null;
    }

    private int[] findMove(Board board, char s) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board.isCellEmpty(r, c)) {
                    board.setCell(r, c, s);
                    boolean wins = board.checkWin(s);
                    board.setCell(r, c, '-'); // undo
                    if (wins) return new int[]{r, c};
                }
            }
        }
        return null;
    }
}