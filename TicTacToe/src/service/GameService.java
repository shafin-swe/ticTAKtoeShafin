package service;

import java.util.Arrays;
import model.Player;

public class GameService {
    private char[] board = new char[9];
    private Player playerX = new Player("Player 1", 'X');
    private Player playerO = new Player("Player 2", 'O');
    private Player currentPlayer;
    private Player winner;
    private boolean gameOver;
    private int draws;
    private int[] winningLine;

    // 3 rows, 3 columns and 2 diagonals (zero-based indexes).
    private final int[][] WINNING_LINES = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
        {0, 4, 8}, {2, 4, 6}
    };

    public GameService() {
        newRound();
    }

    public boolean playMove(int index) {
        // Reject invalid moves, occupied cells and completed games.
        if (index < 0 || index >= board.length || gameOver || board[index] != ' ') {
            return false;
        }

        board[index] = currentPlayer.getSymbol();
        winningLine = checkWin();

        if (winningLine != null) {
            winner = currentPlayer;
            winner.increaseScore();
            gameOver = true;
        } else if (isBoardFull()) {
            draws++;
            gameOver = true;
        } else {
            // Change turns only if the round is still running.
            if (currentPlayer == playerX) {
                currentPlayer = playerO;
            } else {
                currentPlayer = playerX;
            }
        }
        return true;
    }

    private int[] checkWin() {
        for (int[] line : WINNING_LINES) {
            int a = line[0];
            int b = line[1];
            int c = line[2];
            if (board[a] != ' ' && board[a] == board[b] && board[b] == board[c]) {
                return line;
            }
        }
        return null;
    }

    private boolean isBoardFull() {
        for (char cell : board) {
            if (cell == ' ') {
                return false;
            }
        }
        return true;
    }

    // Clear the board but keep the scoreboard.
    public void newRound() {
        Arrays.fill(board, ' ');
        currentPlayer = playerX;
        winner = null;
        winningLine = null;
        gameOver = false;
    }

    // Clear the board and all scores.
    public void resetGame() {
        playerX.resetScore();
        playerO.resetScore();
        draws = 0;
        newRound();
    }

    public char getCell(int index) {
        return board[index];
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Player getWinner() {
        return winner;
    }

    public Player getPlayerX() {
        return playerX;
    }

    public Player getPlayerO() {
        return playerO;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getDraws() {
        return draws;
    }

    public int[] getWinningLine() {
        return winningLine == null ? null : winningLine.clone();
    }
}
