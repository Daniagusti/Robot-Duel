package gameconstants;
public class Recharge extends Move {
public Recharge() {
    super("Recharge", 0);
}

@Override
public boolean canUse(Robot robot) {
    return robot.getEnergy() < GameConstants.getMAX_E();
}

@Override
public void execute(Robot player, Robot opponent)
        throws InvalidMoveException {

    if (!canUse(player)) {
        throw new InvalidMoveException("Recharge is not available");
    }

    int newEnergy = player.getEnergy() + 3;

    if (newEnergy > GameConstants.getMAX_E()) {
        newEnergy = GameConstants.getMAX_E();
    }

    player.setEnergy(newEnergy);
}
}