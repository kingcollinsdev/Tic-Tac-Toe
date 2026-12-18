# ♟️ JavaFX Tic-Tac-Toe (B202)

A classic Tic-Tac-Toe desktop game built with Java and JavaFX, featuring a custom chessboard-inspired UI, a rule-based computer opponent, and responsive multithreading.

## video demo
https://www.youtube.com/watch?v=oifd0a2vvdE

## ✨ Features
* **Chessboard-Themed GUI:** Alternating cream (`#f0d9b5`) and walnut (`#b58863`) squares with bold espresso (`#1f1a17`) **X** and crimson (`#8b0000`) **O** marks on a dark wood background (`#2c221e`).
* **Rule-Based AI Opponent:** The computer checks for winning moves first, blocks your winning moves second, and falls back to the first available square.
* **Non-Blocking Multithreading:** Uses a background `Thread` with a 500 ms delay and `Platform.runLater(...)` so the computer feels natural without freezing the JavaFX UI thread. A turn-lock flag prevents extra clicks while the CPU is thinking.
* **Object-Oriented Design:** Built with an interface (`GameBoard`), an abstract base class (`Player`), inheritance (`HumanPlayer`, `ComputerPlayer`), and a custom checked exception (`InvalidMoveException`).

* <img width="517" height="657" alt="Screenshot 2026-12-18 092155" src="https://github.com/user-attachments/assets/dc67fca7-afd1-44d4-a5ac-4a765fa7e0cd" />


## 🏗️ Project Structure
| File | Description |
| :--- | :--- |
| `Main.java` | Entry point that launches the JavaFX application (`Application.launch`). |
| `GameApp.java` | JavaFX GUI, chessboard styling, turn management, and background thread handling. |
| `GameBoard.java` | Interface defining the board contract. |
| `Board.java` | Implements `GameBoard` using a `3×3` `char` grid (`'-'` for empty cells), win/draw detection, and move placement. |
| `Player.java` | Abstract base class holding player name and symbol. |
| `HumanPlayer.java` | Concrete player class representing the human user (`X`). |
| `ComputerPlayer.java` | Concrete player class (`O`) with win-and-block move evaluation. |
| `InvalidMoveException.java` | Custom checked exception thrown when a move targets an invalid or occupied cell. |

## 🚀 How to Run
1. Make sure you have **Java JDK** and **JavaFX** configured in your IDE or project path.
2. Open the project folder in your IDE (e.g., IntelliJ IDEA or Eclipse).
3. Run **`Main.java`** to launch the game window.
