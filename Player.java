/**
 * Base class for any Connect 4 player.
 */
public abstract class Player {

    private final CellState token;

    /**
     * Stores the token used by this player.
     */
    public Player(CellState token) {
        this.token = token;
    }

    /**
     * Returns the token this player places on the board.
     */
    public CellState getToken() {
        return token;
    }

    /**
     * Gets the next move as a zero-based column index.
     */
    public abstract int getMove(Board board);
}
