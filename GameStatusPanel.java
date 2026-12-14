
package gameconstants; 

import javax.swing.*;
import java.awt.*;

public class GameStatusPanel extends JPanel {

    private JLabel humanName;
    private JLabel humanHealth;
    private JLabel humanEnergy;
    private JLabel humanShield;

    private JLabel computerName;
    private JLabel computerHealth;
    private JLabel computerEnergy;
    private JLabel computerShield;

    private JLabel round;
    private JLabel turn;

    private JLabel humanLastMove;
    private JLabel computerLastMove;

    private JLabel result;
    private JLabel message;

    public GameStatusPanel() {

        setLayout(new GridLayout(0, 1, 5, 5));

        humanName = new JLabel("Human");
        humanHealth = new JLabel("Health: 30");
        humanEnergy = new JLabel("Energy: 5");
        humanShield = new JLabel("Shield: Inactive");

        computerName  = new JLabel("Computer");
        computerHealth = new JLabel("Health: 30");
        computerEnergy = new JLabel("Energy: 5");
        computerShield = new JLabel("Shield: Inactive");

        round = new JLabel("Round: 0");
        turn = new JLabel("Turn: Not started");

        humanLastMove = new JLabel("Human’s last move: None");
        computerLastMove = new JLabel("Computer’s last move: None");

        result = new JLabel("Result: Not finished");
        message = new JLabel("Enter your name to start.");

        add(new JLabel("HUMAN"));
        add(humanName);
        add(humanHealth);
        add(humanEnergy);
        add(humanShield);

        add(new JLabel("COMPUTER"));
        add(computerName);
        add(computerHealth);
        add(computerEnergy);
        add(computerShield);

        add(round);
        add(turn);

        add(humanLastMove);
        add(computerLastMove);

        add(result);
        add(message);
    }

    public void updateStatus(Game game) {

        humanName.setText("Player: " + game.getHumanName());
        humanHealth.setText("Health: " + game.getHuman().getHealth());
        humanEnergy.setText("Energy: " + game.getHuman().getEnergy());

        if (game.getHuman().isShield()) {
            humanShield.setText("Shield: Active");
        } else {
            humanShield.setText("Shield: Inactive");
        }

        computerHealth.setText("Health: " + game.getComputer().getHealth());
        computerEnergy.setText("Energy: " + game.getComputer().getEnergy());

        if (game.getComputer().isShield()) {
            computerShield.setText("Shield: Active");
        } else {
            computerShield.setText("Shield: Inactive");
        }

        round.setText("Round: " + game.getCurrentRound());

        if (game.isFinished()) {
            turn.setText("Turn: Game Finished");
        } else if (game.isStarted() && game.isHumanTurn()) {
            turn.setText("Turn: " + game.getHumanName());
        } else if (game.isStarted()) {
            turn.setText("Turn: Computer");
        } else {
            turn.setText("Turn: Not started");
        }

        humanLastMove.setText(
                "Human’s last move: " + game.getHumanLastMove());

        computerLastMove.setText(
                "Computer’s last move: " + game.getComputerLastMove());

        if (game.isFinished()) {
            result.setText("Result: " + game.getResult());
        } else {
            result.setText("Result: Game in progress");
        }
    }

    public void setMessage(String message) {
        this.message.setText(message);
    }
}
    


    
            
                 
                   
                   
                   
                                    

