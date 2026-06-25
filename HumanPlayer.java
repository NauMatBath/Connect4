import java.util.Scanner;

/**
 * Handles moves entered by the human player through the console.
 */
public class HumanPlayer extends Player {

    private final Scanner scanner;

    /**
     * Creates a human player with the selected token.
     */
    public HumanPlayer(CellState token) {
        super(token);
        scanner = new Scanner(System.in);
    }

    /**
     * Keeps asking for a column until the player enters a valid move.
     */
    @Override
    public int getMove(Board board) {
        while (true) {
            System.out.print("Enter a column number between 1-7: ");

            if (scanner.hasNextInt()) {
                int column = scanner.nextInt() - 1;

                if (board.isValidMove(column)) {
                    return column;
                }
            } else {
                scanner.next(); // discard invalid input
            }

            System.out.println("Invalid move. Please try again.");
        }
    }
}
