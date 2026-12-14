package gameconstants;
import javax.swing.*;
import java.awt.*;

public class GameControlsPanel extends JPanel {

    private JLabel nameLabel;
    private JTextField nameField;
    private JButton newGameButton;
    private JButton exitButton;

    private JButton attackButton;
    private JButton shieldButton;
    private JButton repairButton;
    private JButton rechargeButton;

    private JPanel topPanel;
    private JPanel movesPanel;

    public GameControlsPanel() {
        setLayout(new BorderLayout(5, 5));

        topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());

        nameLabel = new JLabel("Player Name:");
        nameField = new JTextField(12);
        newGameButton = new JButton("New Game");
        exitButton = new JButton("Exit");

        topPanel.add(nameLabel);
        topPanel.add(nameField);
        topPanel.add(newGameButton);
        topPanel.add(exitButton);

        movesPanel = new JPanel();
        movesPanel.setLayout(new GridLayout(1, 4, 5, 5));

        attackButton = new JButton("Attack (3)");
        shieldButton = new JButton("Shield (2)");
        repairButton = new JButton("Repair (3)");
        rechargeButton = new JButton("Recharge (0)");

        movesPanel.add(attackButton);
        movesPanel.add(shieldButton);
        movesPanel.add(repairButton);
        movesPanel.add(rechargeButton);

        add(topPanel, BorderLayout.NORTH);
        add(movesPanel, BorderLayout.CENTER);
    }

    public String getPlayerName() {
        return nameField.getText();
    }

    public void setMoveButtonsEnabled(boolean enabled) {
        attackButton.setEnabled(enabled);
        shieldButton.setEnabled(enabled);
        repairButton.setEnabled(enabled);
        rechargeButton.setEnabled(enabled);
    }

    public JTextField getNameField() {
        return nameField;
    }

    public JButton getNewGameButton() {
        return newGameButton;
    }

    public JButton getExitButton() {
        return exitButton;
    }

    public JButton getAttackButton() {
        return attackButton;
    }

    public JButton getShieldButton() {
        return shieldButton;
    }

    public JButton getRepairButton() {
        return repairButton;
    }

    public JButton getRechargeButton() {
        return rechargeButton;
    }
}