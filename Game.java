import java.util.Scanner;

/**
 * Controls the main menu and the turn-by-turn game loop.
 */
public class Game {

    private final Board board;
    private final Player humanPlayer;
    private final Player computerPlayer;

    /**
     * Sets up a new board with one human player and one computer player.
     */
    public Game() {
        board = new Board();
        humanPlayer = new HumanPlayer(CellState.PLAYER_ONE);
        computerPlayer = new ComputerPlayer(CellState.PLAYER_TWO);
    }

    /**
     * Runs one game until the player wins, the computer wins, or the board is full.
     */
    public void start() {
        System.out.println("Welcome to Connect 4");
        System.out.println("You are Y. The computer is R.");
        System.out.println("Choose a column between 1 and 7.");
        System.out.println();

        Player currentPlayer = humanPlayer;
        boolean gameOver = false;

        board.printBoard();

        while (!gameOver) {
            int column = currentPlayer.getMove(board);

            board.placeToken(column, currentPlayer.getToken());
            board.printBoard();

            if (board.isGameWon(currentPlayer.getToken())) {
                if (currentPlayer == humanPlayer) {
                    System.out.println("You win!");
                    returnToMainMenu();
                } else {
                    System.out.println("Computer wins!");
                    returnToMainMenu();
                }
                gameOver = true;
            } else if (board.isBoardFull()) {
                System.out.println("The game is a draw!");
                gameOver = true;
                returnToMainMenu();
            } else {
                currentPlayer = switchPlayer(currentPlayer);
            }
        }
    }

    /**
     * Alternates turns between the human and computer players.
     */
    private Player switchPlayer(Player currentPlayer) {
        if (currentPlayer == humanPlayer) {
            return computerPlayer;
        } else {
            return humanPlayer;
        }
    }

    /**
     * Shows the main menu and handles the player's menu selection.
     */
    public void printMainMenu(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("WELCOME TO CONNECT 4");
        int option;
        
        while (true) {
            try {
                System.out.println("Select one of the following options");
                System.out.println("1. Instructions");
                System.out.println("2. Start Game");
                System.out.println("3. Exit");
        
                option = scanner.nextInt();
        
                if (option < 1 || option > 3) {
                    System.out.println("Invalid option");
                    continue;
                }
        
                switch (option) {
                    case 1:
                        displayInstructions();
                        System.out.println("\nReturning to Main Menu\n");
                        break;
        
                    case 2:
                        start();
                        break;
        
                    case 3:
                        System.out.println("Goodbye, thanks for playing");
                        System.exit(0);
                        break;
                }
        
            } catch (Exception e) {
                System.out.println("Invalid Input");
                scanner.nextLine(); // clears the invalid input
            }
        }
    }

    /**
     * Displays the basic rules of Connect 4.
     */
    private void displayInstructions(){
        System.out.println("Connect4 is a game that is played between a human and a computer\n" +
                        "player, on a 6x7 grid. The goal is to connect 4 tokens either diagonally, horizontally or vertically.");
    }

    /**
     * Sends the player back to the menu after a game ends.
     */
    private void returnToMainMenu(){
        System.out.println("");
        System.out.println("Returning to main menu");
        System.out.println("");
        printMainMenu();
    }
}
