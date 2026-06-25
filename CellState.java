/**
 * Represents the possible contents of one board cell.
 */
public enum CellState {
    EMPTY('.'),
    PLAYER_ONE('Y'),
    PLAYER_TWO('R');

    private final char symbol;

    /**
     * Stores the character used when printing this cell state.
     */
    CellState(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Returns the printable symbol for this cell state.
     */
    public char getSymbol() {
        return symbol;
    }
}
