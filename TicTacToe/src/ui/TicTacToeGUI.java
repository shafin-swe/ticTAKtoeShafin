package ui;

import javax.swing.*;
import java.awt.*;
import model.Player;
import service.GameService;

public class TicTacToeGUI extends JFrame {
    private GameService gameService;
    private JButton[] buttons = new JButton[9];
    private JLabel statusLabel;
    private JLabel scoreX;
    private JLabel scoreO;
    private JLabel scoreDraw;

    // Colors are kept here so the theme is easy to change.
    private final Color BACKGROUND = new Color(17, 19, 32);
    private final Color CELL = new Color(35, 40, 60);
    private final Color PURPLE = new Color(190, 153, 255);
    private final Color BLUE = new Color(110, 185, 255);
    private final Color WHITE = new Color(240, 242, 250);
    private final Color GREEN = new Color(125, 236, 186);
    private final Color WIN_CELL = new Color(35, 80, 68);

    public TicTacToeGUI() {
        gameService = new GameService();
        setTitle("Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(14, 14));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));

        // Top: title, instructions and current turn.
        JPanel topPanel = new JPanel(new GridLayout(3, 1, 0, 5));
        topPanel.setOpaque(false);
        JLabel title = createLabel("TIC-TAC-TOE", 30, WHITE);
        JLabel subtitle = createLabel("LOCAL TWO-PLAYER GAME", 12, BLUE);
        statusLabel = createLabel("", 19, PURPLE);
        topPanel.add(title);
        topPanel.add(subtitle);
        topPanel.add(statusLabel);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Center: nine buttons arranged in a 3 x 3 grid.
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 7, 7));
        boardPanel.setOpaque(false);
        boardPanel.setPreferredSize(new Dimension(360, 360));
        for (int i = 0; i < buttons.length; i++) {
            JButton button = new JButton();
            button.setFont(new Font("SansSerif", Font.BOLD, 62));
            button.setFocusPainted(false);
            button.setContentAreaFilled(true);
            button.setOpaque(true);
            button.setBorder(BorderFactory.createLineBorder(new Color(67, 75, 108)));
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            final int index = i; // Remember which button was clicked.
            button.addActionListener(e -> handleMove(index));
            buttons[i] = button;
            boardPanel.add(button);
        }
        mainPanel.add(boardPanel, BorderLayout.CENTER);

        // Bottom: scoreboard and round controls.
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        bottomPanel.setOpaque(false);
        JPanel scoreboard = new JPanel(new GridLayout(1, 3, 6, 0));
        scoreboard.setOpaque(false);
        scoreX = createLabel("", 13, PURPLE);
        scoreDraw = createLabel("", 13, WHITE);
        scoreO = createLabel("", 13, BLUE);
        scoreboard.add(scoreX);
        scoreboard.add(scoreDraw);
        scoreboard.add(scoreO);
        bottomPanel.add(scoreboard);

        JPanel controls = new JPanel(new GridLayout(1, 2, 8, 0));
        controls.setOpaque(false);
        JButton newRoundButton = new JButton("New round");
        JButton resetButton = new JButton("Reset scores");
        newRoundButton.addActionListener(e -> {
            gameService.newRound();
            refreshBoard();
        });
        resetButton.addActionListener(e -> {
            gameService.resetGame();
            refreshBoard();
        });
        controls.add(newRoundButton);
        controls.add(resetButton);
        bottomPanel.add(controls);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        refreshBoard();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JLabel createLabel(String text, int size, Color color) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, size));
        label.setForeground(color);
        return label;
    }

    private void handleMove(int index) {
        if (gameService.playMove(index)) {
            refreshBoard();
        }
    }

    // Update the interface using the current game state.
    private void refreshBoard() {
        for (int i = 0; i < buttons.length; i++) {
            char symbol = gameService.getCell(i);
            buttons[i].setText(symbol == ' ' ? "" : String.valueOf(symbol));
            buttons[i].setForeground(symbol == 'X' ? PURPLE : BLUE);
            buttons[i].setBackground(CELL);
        }

        int[] line = gameService.getWinningLine();
        if (line != null) {
            for (int index : line) {
                buttons[index].setBackground(WIN_CELL);
                buttons[index].setForeground(GREEN);
            }
        }

        Player winner = gameService.getWinner();
        if (winner != null) {
            statusLabel.setText(winner.getName() + " (" + winner.getSymbol() + ") wins!");
            statusLabel.setForeground(GREEN);
        } else if (gameService.isGameOver()) {
            statusLabel.setText("It's a draw!");
            statusLabel.setForeground(WHITE);
        } else {
            Player current = gameService.getCurrentPlayer();
            statusLabel.setText(current.getName() + " (" + current.getSymbol() + ")'s turn");
            statusLabel.setForeground(current.getSymbol() == 'X' ? PURPLE : BLUE);
        }

        scoreX.setText(gameService.getPlayerX().displayDetails());
        scoreO.setText(gameService.getPlayerO().displayDetails());
        scoreDraw.setText("Draws: " + gameService.getDraws());
    }
}
