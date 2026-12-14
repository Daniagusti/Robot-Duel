package gameconstants;
public abstract class Move {
    private String name;
    private int energyCost;

    public Move(String name, int energyCost) {
        this.name = name;
        this.energyCost = energyCost;
    }

    public String getName() {
        return name;
    }

    public int getEnergyCost() {
        return energyCost;
    }

    public boolean canUse(Robot robot) {
        return robot.getEnergy() >= energyCost;
    }

    public abstract void execute(Robot player, Robot opponent)
            throws InvalidMoveException;
}

