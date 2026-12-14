package gameconstants;
public class GameConstants {
private static final int MAX_H=30;
private static final int MIN_H=0;
private static final int START_H=30;
private static final int MAX_E=10;
private static final int MIN_E=0;
private static final int START_E=5;
private static final int REPAIR_AMOUNT = 5;

public static int getREPAIR_AMOUNT() {
    return REPAIR_AMOUNT;
}

    public static int getMAX_H() {
        return MAX_H;
    }

    public static int getMIN_H() {
        return MIN_H;
    }

    public static int getSTART_H() {
        return START_H;
    }

    public static int getMAX_E() {
        return MAX_E;
    }

    public static int getMIN_E() {
        return MIN_E;
    }

    public static int getSTART_E() {
        return START_E;
    }

public static int getRandomNumber(int min, int max){
    return (int)(Math.random()*(max-min+1))+min;
}
}
