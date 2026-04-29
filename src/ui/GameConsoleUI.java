package ui;

import core.GameLogic;
import core.ComputerPlayer;

import java.util.Scanner;

public class GameConsoleUI {

    private static final int BOARD_WIDTH = 10;
    private static final int BOARD_HEIGHT = 10;
    public static final int CELL_WIDTH = 3;
    public static final int START_SQUARE = 1;
    public static final int DIRECTION = 2;
    public static final int COMPUTER_INDX = 1;


    private final GameLogic logic; //instantiate logic
    private final Scanner scanner; //instantiate scanner

    private boolean vsComp = false;
    private final ComputerPlayer cpu = new ComputerPlayer();

    //ansi for red text
    private static final String RED = "\u001B[31m";
    private static final String ORIG = "\u001B[0m";
    private static final String red(String str) {
        return RED + str + ORIG;
    }

    //handles user input, board print and game flow
    public GameConsoleUI(GameLogic logic) {
        this.logic = logic;
        this.scanner = new Scanner(System.in);
    }

    //start point of the game
    public static void main(String[] args) {
        GameLogic logic = new GameLogic();
        GameConsoleUI ui = new GameConsoleUI(logic);
        ui.run();
    }

    //game loop
    public void run() {
        System.out.println("Begin Game.");
        askMode();
        printBoard();

        while (!logic.Won()) {
            int p = logic.getCurrentPlayer();
            if (vsComp && p == COMPUTER_INDX) {
                System.out.printf("%n Computer (Player %d) is rolling...%n", p + 1);
                int roll = cpu.playTurn(logic);
                System.out.println(roll);
            } else {
                System.out.printf("%n Player %d - your turn. Press the <<Enter>> key to roll the dice.%n", p + 1);
                waitForEnter();
                int roll = logic.rollDice();
                System.out.println(roll);
                logic.moveCurrentPlayer(roll);
            }

            printBoard();

            if (!logic.Won()) {
                logic.switchTurn();
            }
        }

        int winner = logic.getWinnerIndex();
        System.out.printf("%nPlayer %d wins!%n", winner + 1);
    }

    //wait for the user to press enter
    private void waitForEnter() {
        scanner.nextLine();
    }

    //prints the board with current user positions
    private void printBoard() {
        int[] pos = logic.getPositions(); //position for p1 p2

        // iterates rows top to bottom, and numbers right to left
        for (int row = BOARD_HEIGHT - 1; row >= 0; row--) {
            StringBuilder sb = new StringBuilder();
            sb.append("|");
            for (int col = 0; col < BOARD_WIDTH; col++) {
                int square = boardNum(row, col);
                String cell = cellLabel(square, pos);
                String adj = String.format("%" + CELL_WIDTH + "s", cell);
                String colr = colrIfUsed (cell, adj);
                sb.append(colr).append("|");
            }
            System.out.println(sb);
        }
    }

    //calculates the numbers for the board and alternates direction
    private int boardNum(int rowBottom, int col) {
        int base = rowBottom * BOARD_WIDTH;
        boolean leftToRight = (rowBottom % DIRECTION == 0); //direction of the row
        if (leftToRight) {
            return base + col + START_SQUARE;
        } else {
            return base + (BOARD_WIDTH - col);
        }
    }

    //returns the right label for the square where the players are located
    private String playerPos(int square, int[] pos) {
        String p1 = (pos[0] == square) ? "P1" : null;
        String p2 = (pos[1] == square) ? "P2" : null;

        //keep columns aligned incase both players are in the same spot
        if (p1 != null && p2 != null) {
            return "P12";
        }
        if (p1 != null) return "P1";
        if (p2 != null) return "P2";

        return String.valueOf(square);
    }

    // ----------------------------------------------------------------
    //ver. 2 - adding snakes and ladders
    private String cellLabel(int sq, int[] pos) {
        String player = playerPos(sq, pos);
        if(!player.equals(String.valueOf(sq)))
            return player;

        int[] ladS = logic.getLadderStart();
        int[] ladE = logic.getLadderEnd();
        int[] snakeS = logic.getSnakeStart();
        int[] snakeE = logic.getSnakeEnd();

        for(int i = 0; i < ladS.length; i++)
            if (sq == ladS[i])
                return ("L" + (i + 1));

        for(int i = 0; i < ladE.length; i++)
            if (sq == ladE[i])
                return ("H" + (i + 1));

        for(int i = 0; i < snakeS.length; i++)
            if (sq == snakeS[i])
                return ("S" + (i + 1));

        for(int i = 0; i < snakeE.length; i++)
            if (sq == snakeE[i])
                return ("T" + (i + 1));

        return String.valueOf(sq);
    }

    //---------------------------------------------------------------
    //ver. 3 - adding computer player & color to player position cells
    // and snakes and ladders
    private void askMode(){
        System.out.print("Play against computer? y/n: ");
        String str = scanner.nextLine().trim().toLowerCase();
        vsComp = str.startsWith("y");
    }

    private boolean ifUsed(String str){
        return str.startsWith("P") || str.startsWith("L") || str.startsWith("H")
                || str.startsWith("S") || str.startsWith("T");
    }

    private String colrIfUsed(String str, String adj){
        return ifUsed(str) ? red(adj) : adj;
    }

}

