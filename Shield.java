package gameconstants;

public class Shield extends Move {
    public Shield() {
        super("Shield", 2);
    }

    @Override
    public void execute(Robot player, Robot opponent)
            throws InvalidMoveException {
        if (!canUse(player)) {
            throw new InvalidMoveException("Not enough energy");
        }
        player.setEnergy(player.getEnergy() - getEnergyCost());
        player.setShield(true);
    }
}
