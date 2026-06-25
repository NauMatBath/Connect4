/**
 * Represents the Connect 4 board and contains the game-rule checks.
 */
public class Board {

    private final int ROWS = 6;
    private final int COLS = 7;

    private final CellState[][] grid;

    /**
     * Creates an empty 6 row by 7 column Connect 4 grid.
     */
    public Board() {
        grid = new CellState[ROWS][COLS];
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                grid[row][col] = CellState.EMPTY;
            }
        }
    }

    public boolean isColumnFull(int col) {
        return grid[0][col] != CellState.EMPTY; // When a player places a token, it falls to the lowest available row.
    }

    /**
     * Checks whether every column is full.
     */
    public boolean isBoardFull() {
        for (int col = 0; col < COLS; col++) {
            if (!isColumnFull(col)) {
                return false;
            }
        }

        return true;
    }

    /**
     * A move is valid when the column exists and still has space.
     */
    public boolean isValidMove(int column) {
        return column >= 0 && column < COLS && !isColumnFull(column);
    }

    /**
     * Drops a token into the lowest empty row of the chosen column.
     */
    public void placeToken(int col, CellState token) {
        if (!isValidMove(col)) {
            return;
        }

        for (int row = ROWS - 1; row >= 0; row--) {
            if (grid[row][col] == CellState.EMPTY) {
                grid[row][col] = token;
                return;
            }
        }
    }

    /**
     * Searches each row for four matching tokens in a horizontal line.
     */
    private boolean isHorizontalWon(CellState token){
        for(int row = 0; row < ROWS; row++){
            for (int col = 0; col <= COLS-4; col++){
                if(grid[row][col] == token &&
                    grid[row][col+1] == token &&
                    grid[row][col+2] == token &&
                    grid[row][col+3] == token 
                ){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Searches each column for four matching tokens in a vertical line.
     */
    private boolean isVerticalWon(CellState token){
        for(int row = 0; row <= ROWS -4; row++){
            for (int col = 0; col < COLS; col++){
                if(grid[row][col] == token &&
                    grid[row+1][col] == token &&
                    grid[row+2][col] == token &&
                    grid[row+3][col] == token 
                ){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Searches both diagonal directions for four matching tokens.
     */
    private boolean isDiagonalWon(CellState token){
        for(int row = 0; row <= ROWS-4; row++){
            for (int col = 0; col <= COLS-4; col++){
                if(grid[row][col] == token &&
                    grid[row+1][col+1] == token &&
                    grid[row+2][col+2] == token &&
                    grid[row+3][col+3] == token 
                ){
                    return true;
                }
            }
        }
        // Check diagonals from bottom-left to top-right
        for (int row = 3; row < ROWS; row++) {
            for (int column = 0; column <= COLS - 4; column++) {
                if (grid[row][column] == token
                        && grid[row - 1][column + 1] == token
                        && grid[row - 2][column + 2] == token
                        && grid[row - 3][column + 3] == token) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks every possible winning direction for the provided token.
     */
    public boolean isGameWon(CellState token){
        return isDiagonalWon(token) || isHorizontalWon(token) || isVerticalWon(token);
    }

    /**
     * Prints the current board to the console.
     */
    public void printBoard(){
        for(int row = 0; row < ROWS; row++){
            System.out.println("|");
            
            for(int col=0; col < COLS; col++){
                System.out.print(" " + grid[row][col].getSymbol() + " |");
            }
            System.out.println();
        }
        System.out.println("  1   2   3   4   5   6   7");
    }

}
