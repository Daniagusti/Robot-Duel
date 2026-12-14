package gameconstants;


public class Robot {
    private int health= GameConstants.getSTART_H();
    private int energy=GameConstants.getSTART_E();
    private boolean shield = false;

    public Robot(int health , int energy, boolean shield) {
        setHealth(health);
        setEnergy(energy);
        this.shield=shield;
    }
public void restoreHealth(int amount) {
    setHealth(Math.min(GameConstants.getMAX_H(), health + amount));
}
public void restoreEnergy(int amount) {
    setEnergy(Math.min(GameConstants.getMAX_E(), energy + amount));
}
    

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
       
        if ( health> GameConstants.getMAX_H()||health<GameConstants.getMIN_H()){
            return;
        }
       
         
         this.health=health;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        if (energy>GameConstants.getMAX_E()||energy<GameConstants.getMIN_E()){
            return;
        }
        this.energy = energy;
    }

    public boolean isShield() {
        return shield;
    }

    public void setShield(boolean shield) {
    
        
        this.shield = shield;
    }
    public void reset(){
        setHealth(GameConstants.getSTART_H());
        setEnergy(GameConstants.getSTART_E());
        setShield(false);
        
    }
}
