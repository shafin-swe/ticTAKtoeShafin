package main;

import javax.swing.SwingUtilities;
import ui.TicTacToeGUI;

public class Main {
    public static void main(String[] args) {
        // Start the GUI on Swing's event dispatch thread.
        SwingUtilities.invokeLater(() -> {
            new TicTacToeGUI();
        });
    }
}
