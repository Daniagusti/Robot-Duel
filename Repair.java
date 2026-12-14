package gameconstants;
public class Repair extends Move {
public Repair() {
    super("Repair", 3);
}

@Override
public boolean canUse(Robot robot) {
    return robot.getEnergy() >= getEnergyCost()
            && robot.getHealth() < GameConstants.getMAX_H();
}

@Override
public void execute(Robot player, Robot opponent)
        throws InvalidMoveException {

    if (!canUse(player)) {
        throw new InvalidMoveException("Repair is not available");
    }

    player.setEnergy(player.getEnergy() - getEnergyCost());
    player.restoreHealth(GameConstants.getREPAIR_AMOUNT());
}
}
