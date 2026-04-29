package core;

public class ComputerPlayer {
    public int playTurn(GameLogic logic){
        int roll = logic.rollDice();
        logic.moveCurrentPlayer(roll);
        return roll;
    }
}
