import java.util.Random;

/**
 * Chooses random valid moves for the computer player.
 */
public class ComputerPlayer extends Player {

    private final Random random;

    /**
     * Creates a computer player with the selected token.
     */
    public ComputerPlayer(CellState token) {
        super(token);
        random = new Random();
    }

    /**
     * Randomly selects a column and retries until the move is valid.
     */
    @Override
    public int getMove(Board board) {
        int column;
        
        do {
            column = random.nextInt(7);
        } while (!board.isValidMove(column));

        System.out.println("Computer chooses column " + (column + 1));

        return column;
    }
}
