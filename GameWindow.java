

package gameconstants; 

import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {

    private Game game;
    private GameControlsPanel controlsPanel;
    private GameStatusPanel statusPanel;
    private boolean computerThinking = false;

    public GameWindow() {
        super("Robot Battle");

        game = new Game();
        statusPanel = new GameStatusPanel();
        controlsPanel = new GameControlsPanel();

        setLayout(new BorderLayout());
        add(statusPanel, BorderLayout.CENTER);
        add(controlsPanel, BorderLayout.SOUTH);

        setupListeners();
        controlsPanel.setMoveButtonsEnabled(false);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 750);
        setLocationRelativeTo(null);
    }

   
    private void setupListeners() {
        controlsPanel.getNewGameButton().addActionListener(e -> startNewGame());
        controlsPanel.getExitButton().addActionListener(e -> System.exit(0));

        controlsPanel.getAttackButton().addActionListener(e -> onHumanMove(findMove("Attack")));
        controlsPanel.getShieldButton().addActionListener(e -> onHumanMove(findMove("Shield")));
        controlsPanel.getRepairButton().addActionListener(e -> onHumanMove(findMove("Repair")));
        controlsPanel.getRechargeButton().addActionListener(e -> onHumanMove(findMove("Recharge")));
    }

    
    private Move findMove(String name) {
        for (Move m : game.getMoves()) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }
private void playComputerTurn() {
    computerThinking = true;
    updateMoveButtons();

    Timer timer = new Timer(1000, e -> {
        try {
            String compMsg = game.playComputerMove();
            statusPanel.setMessage(compMsg);

            computerThinking = false;
            refresh();

            if (game.isFinished()) {
                showGameOver();
            }

        } catch (InvalidMoveException ex) {
            computerThinking = false;
            statusPanel.setMessage(ex.getMessage());
            refresh();
        }
    });

    timer.setRepeats(false);
    timer.start();
}
    public void startNewGame() {
    String name = controlsPanel.getPlayerName().trim();

    if (name.isEmpty()) {
        name = "Player";
    }

    computerThinking = false;

    try {
        game.startNewGame(name);
        statusPanel.setMessage("Game started. Choose your move.");
        refresh();

        if (!game.isHumanTurn()) {
            playComputerTurn();
        }

    } catch (InvalidMoveException ex) {
        statusPanel.setMessage(ex.getMessage());
    }
}

   public void onHumanMove(Move move) {
    if (move == null || !game.isStarted()
            || !game.isHumanTurn() || game.isFinished()
            || computerThinking) {
        return;
    }

    try {
        String msg = game.playHumanMove(move);
        statusPanel.setMessage(msg);
        refresh();

        if (game.isFinished()) {
            showGameOver();
            return;
        }

        playComputerTurn();

    } catch (InvalidMoveException ex) {
        statusPanel.setMessage(ex.getMessage());
    }
}
    private void refresh() {
        statusPanel.updateStatus(game);
        updateMoveButtons();
    }

   
    private void updateMoveButtons() {
        boolean myTurn = game.isStarted() && game.isHumanTurn()
                && !game.isFinished() && !computerThinking;

        controlsPanel.getAttackButton().setEnabled(myTurn && canUse("Attack"));
        controlsPanel.getShieldButton().setEnabled(myTurn && canUse("Shield"));
        controlsPanel.getRepairButton().setEnabled(myTurn && canUse("Repair"));
        controlsPanel.getRechargeButton().setEnabled(myTurn && canUse("Recharge"));
    }

    private boolean canUse(String moveName) {
        Move m = findMove(moveName);
        return m != null && m.canUse(game.getHuman());
    }

    private void showGameOver() {
        JOptionPane.showMessageDialog(this,
                game.getResult() + "\nPress New Game to play again.",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public Game getGame() {
        return game;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameWindow().setVisible(true));
    }
}