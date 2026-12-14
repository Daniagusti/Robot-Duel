package gameconstants;

import javax.swing.SwingUtilities;

public class MainTest {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            GameWindow window = new GameWindow();
            window.setVisible(true);
        });

    }
}

