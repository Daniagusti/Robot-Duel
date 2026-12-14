package gameconstants;
public class Game {
private String humanName;
private Robot human;
private Robot computer;
private Move[] moves;
private ComputerPlayer computerPlayer;
private boolean humanTurn;
private boolean started;
private boolean finished;
private int turnCount;
private String humanLastMove;
private String computerLastMove;
private String result;
private String[] history;

public Game() {
human = new Robot(GameConstants.getSTART_H(), GameConstants.getSTART_E(), false);
computer = new Robot(GameConstants.getSTART_H(), GameConstants.getSTART_E(),
false);

moves = new Move[4];
moves[0] = new Attack();
moves[1] = new Shield();
moves[2] = new Repair();
moves[3] = new Recharge();

computerPlayer = new ComputerPlayer();
history = new String[40];

started = false;
finished = false;
turnCount = 0;
humanLastMove = "";
computerLastMove = "";

result = "";
}

public void startNewGame(String name) throws InvalidMoveException {
if (name == null || name.trim().isEmpty()) {
throw new InvalidMoveException("Please enter a valid name.");
}

humanName = name.trim();
human.reset();
computer.reset();

started = true;
finished = false;
turnCount = 0;
humanLastMove = "";
computerLastMove = "";
result = "";
history = new String[40];

int pick = GameConstants.getRandomNumber(0, 1);
if (pick == 0) {
humanTurn = true;
} else {
humanTurn = false;
}
}

public String playHumanMove(Move move) throws InvalidMoveException {
if (!started || finished) {
throw new InvalidMoveException("Start a new game first");
}
if (!humanTurn) {
throw new InvalidMoveException("Not your turn");
}
return runMove(move, human, computer, true);
}

public String playComputerMove() throws InvalidMoveException {
if (!started || finished) {
throw new InvalidMoveException("Start a new game first");
}
if (humanTurn) {
throw new InvalidMoveException("Not computer turn");
}
Move move = computerPlayer.chooseMove(computer, human, moves);
return runMove(move, computer, human, false);
}

private String runMove(Move move, Robot actor, Robot opponent, boolean isHuman)
throws InvalidMoveException {
if (move == null) {
throw new InvalidMoveException("Invalid move");
}
move.execute(actor, opponent);
opponent.setShield(false);

int round = getCurrentRound();

String playerName;
if (isHuman) {
playerName = humanName;
humanLastMove = move.getName();
} else {
playerName = "Computer";
computerLastMove = move.getName();
}

String text = "Round " + round + ": " + playerName + " used " + move.getName();
history[turnCount] = text;
turnCount++;

checkGameEnd(playerName, opponent);

if (!finished) {

humanTurn = !humanTurn;
}

return text;
}

private void checkGameEnd(String currentPlayer, Robot opponent) {
if (opponent.getHealth() == 0) {
finished = true;
result = currentPlayer + " wins";
} else if (turnCount == 40) {
finished = true;
if (human.getHealth() > computer.getHealth()) {
result = humanName + " wins";
} else if (computer.getHealth() > human.getHealth()) {
result = "Computer wins";
} else {
result = "Draw";
}
}
}

public int getCurrentRound() {
if (!started) {
return 0;
}
int round = (turnCount / 2) + 1;
if (round > 20) {
return 20;
}
return round;
}

public String getHumanName() {
return humanName;
}

public Robot getHuman() {

return human;
}

public Robot getComputer() {
return computer;
}

public Move[] getMoves() {
return moves;
}

public boolean isHumanTurn() {
return humanTurn;
}

public boolean isStarted() {
return started;
}

public boolean isFinished() {
return finished;
}

public int getTurnCount() {
return turnCount;
}

public String getHumanLastMove() {
return humanLastMove;
}

public String getComputerLastMove() {
return computerLastMove;
}

public String getResult() {
return result;
}

public String[] getHistory() {
return history;
}
}