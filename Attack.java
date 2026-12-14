package gameconstants;
public class Attack extends Move {
    public Attack() {
        super("Attack", 3);
    }

    @Override
    public void execute(Robot player, Robot opponent)
            throws InvalidMoveException {
        if (!canUse(player)) {
            throw new InvalidMoveException("Not enough energy");
        }
        player.setEnergy(player.getEnergy() - getEnergyCost());
        int damage = 6;
        if (opponent.isShield()) {
            damage = 2;
            opponent.setShield(false);
        }
        opponent.setHealth(Math.max(0, opponent.getHealth() - damage));
    }
}