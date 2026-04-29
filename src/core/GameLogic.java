package core;

import java.util.Random;

public class GameLogic {

    private static final int FINAL_SQUARE = 100;
    private static final int NUM_PLAYERS = 2;
    public static final int DIE_SIDES = 6;

    private final int[] positions = new int[NUM_PLAYERS];     // positions[i] in [0..100]; 0 means start (before square 1)
    private int currentPlayer = 0;         // 0 or 1
    private final Random ran = new Random();

    //ver. 2 - adding snakes and ladders
    private final int[] ladderStart = {2, 6, 8, 15, 27, 33, 41, 58, 70};
    private final int[] ladderEnd = {5, 11, 13, 20, 30, 39, 48, 63, 81};
    private final int[] snakeStart = {11, 35, 73, 99};
    private final int[] snakeEnd = {3, 20, 55, 70};


    public GameLogic() {
    }

    //returns current player
    public int getCurrentPlayer() {
        return currentPlayer;
    }

    //returns player positions
    public int[] getPositions() {
        return new int[] {positions[0], positions[1]};
    }

    //roll a 6 sided die
    public int rollDice() {
        return 1 + ran.nextInt(DIE_SIDES);
    }

    public int moveCurrentPlayer(int steps) {
        int oldPos = positions[currentPlayer];
        int newPos = oldPos + steps;
        if (newPos <= FINAL_SQUARE) {
            newPos = adjPos(newPos);
            positions[currentPlayer] = newPos;
        }
        return positions[currentPlayer];
    }

    //player wins if their position is on square 100
    public boolean Won() {
        return positions[0] == FINAL_SQUARE || positions[1] == FINAL_SQUARE;
    }

    //gets the index of the winner when the gamne is over
    public int getWinnerIndex() {
        if (positions[0] == FINAL_SQUARE) return 0;
        if (positions[1] == FINAL_SQUARE) return 1;
        return -1;
    }

    //changes turns for players
    public void switchTurn() {
        currentPlayer = 1 - currentPlayer;
    }

    // -----------------------------------------------------------------------
    //ver. 2 - adding snakes and ladders

    //adjusts position of the player after stepping on a snake or a ladder field
    private int adjPos(int pos){
        int i = findSq(ladderStart, pos);
        if (i != -1)
            return ladderEnd[i];

        i = findSq(snakeStart, pos);
        if (i != -1)
            return snakeEnd[i];

        return pos;
    }

    //finds the number of the squares for snakes and ladders
    private int findSq(int[] arr, int val){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == val)
                return i;
        }
        return -1;
    }

    //accessor methods for board information
    public int[] getLadderStart() {
        return ladderStart.clone();
    }
    public int[] getLadderEnd() {
        return ladderEnd.clone();
    }
    public int[] getSnakeStart() {
        return snakeStart.clone();
    }
    public int[] getSnakeEnd() {
        return snakeEnd.clone();
    }
}
