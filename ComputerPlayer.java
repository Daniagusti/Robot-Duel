package gameconstants;

import java.util.ArrayList;

public class ComputerPlayer {

public  ComputerPlayer() {
}

public Move chooseMove(Robot me, Robot opponent, Move[] moves) {

    // Rule 1: Attack if it can defeat the opponent
    for (int i = 0; i < moves.length; i++) {
        Move move = moves[i];

        if (move instanceof Attack && move.canUse(me)) {

            int damage = 6;

            if (opponent.isShield()) {
                damage = 2;
            }

            if (opponent.getHealth() <= damage) {
                return move;
            }
        }
    }

    if (me.getHealth() <= 10) {
        for (int i = 0; i < moves.length; i++) {
            Move move = moves[i];
        
              if (move instanceof Repair && move.canUse(me)) {
                return move;
            }
        }
    }

    // Rule 3: Recharge if energy is less than 3
    if (me.getEnergy() < 3) {
        for (int i = 0; i < moves.length; i++) {
            Move move = moves[i];

            if (move instanceof Recharge && move.canUse(me)) {
                return move;
            }
        }
    }

    // Rule 4: Choose randomly from available moves
    ArrayList<Move> available = new ArrayList<Move>();

    for (int i = 0; i < moves.length; i++) {
        if (moves[i].canUse(me)) {
            available.add(moves[i]);
        }
    }

    if (available.isEmpty()) {
        return null;
    }

    int randomIndex = GameConstants.getRandomNumber(
            0, available.size() - 1);

    return available.get(randomIndex);
}
}
