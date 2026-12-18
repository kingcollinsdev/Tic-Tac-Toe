import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameApp extends Application {
    private Board board = new Board();
    private Player human = new HumanPlayer("Player", 'X');
    private Player computer = new ComputerPlayer("CPU", 'O');
    private boolean gameOver = false;
    private boolean isComputerThinking = false;

    private Label statusLabel = new Label("Your turn (X)");
    private Button[][] buttons = new Button[3][3];

    @Override
    public void start(Stage primaryStage) {
        statusLabel.setStyle("-fx-text-fill: #f0d9b5; -fx-font-size: 20px; -fx-font-weight: bold;");

        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                final int r = row;
                final int c = col;
                Button btn = new Button("");
                btn.setPrefSize(110, 110);

                String bgColor = (row + col) % 2 == 0 ? "#f0d9b5" : "#b58863";
                btn.setStyle("-fx-background-color: " + bgColor + "; -fx-font-size: 42px; -fx-font-weight: bold;");

                btn.setOnAction(e -> handleClick(r, c));
                buttons[row][col] = btn;
                gridPane.add(btn, col, row);
            }
        }

        Button resetBtn = new Button("New Game");
        resetBtn.setStyle(
                "-fx-background-color: #d4a373; -fx-text-fill: #1f1a17; " +
                        "-fx-font-size: 16px; -fx-font-weight: bold; -fx-padding: 10 24 10 24; -fx-background-radius: 8;"
        );
        resetBtn.setOnAction(e -> resetGame());

        VBox root = new VBox(20, statusLabel, gridPane, resetBtn);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #2c221e; -fx-padding: 25;");

        primaryStage.setTitle("Tic-Tac-Toe");
        primaryStage.setScene(new Scene(root, 420, 500));
        primaryStage.show();
    }

    private void handleClick(int row, int col) {
        if (gameOver || isComputerThinking) return;

        try {

            board.placeMark(row, col, human.getSymbol());
            setSquareMark(row, col, "X");

            if (board.checkWin('X')) {
                statusLabel.setText("You win!");
                gameOver = true;
                return;
            }
            if (board.isFull()) {
                statusLabel.setText("It's a draw!");
                gameOver = true;
                return;
            }


            isComputerThinking = true;
            statusLabel.setText("Computer is thinking...");

            new Thread(() -> {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                Platform.runLater(() -> {
                    try {
                        int[] move = computer.getMove(board);
                        board.placeMark(move[0], move[1], computer.getSymbol());
                        setSquareMark(move[0], move[1], "O");

                        if (board.checkWin('O')) {
                            statusLabel.setText("Computer wins!");
                            gameOver = true;
                        } else if (board.isFull()) {
                            statusLabel.setText("It's a draw!");
                            gameOver = true;
                        } else {
                            statusLabel.setText("Your turn (X)");
                        }
                    } catch (InvalidMoveException ex) {
                        ex.printStackTrace();
                    } finally {
                        isComputerThinking = false;
                    }
                });
            }).start();

        } catch (InvalidMoveException e) {
            statusLabel.setText("Square already taken!");
        }
    }


    private void setSquareMark(int row, int col, String mark) {
        String bgColor = (row + col) % 2 == 0 ? "#f0d9b5" : "#b58863";
        String textColor = mark.equals("X") ? "#1f1a17" : "#8b0000";
        buttons[row][col].setText(mark);
        buttons[row][col].setStyle(
                "-fx-background-color: " + bgColor + "; " +
                        "-fx-text-fill: " + textColor + "; " +
                        "-fx-font-size: 42px; -fx-font-weight: bold;"
        );
    }

    private void resetGame() {
        board.reset();
        gameOver = false;
        isComputerThinking = false;
        statusLabel.setText("Your turn (X)");
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                String bgColor = (row + col) % 2 == 0 ? "#f0d9b5" : "#b58863";
                buttons[row][col].setText("");
                buttons[row][col].setStyle("-fx-background-color: " + bgColor + "; -fx-font-size: 42px; -fx-font-weight: bold;");
            }
        }
    }
}