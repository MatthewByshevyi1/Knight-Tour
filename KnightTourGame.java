import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * STUDENT WORK: the 2D-array model behind the provided graphical simulator.
 * board[r][c] is 0 when unvisited; 1,2,... is the visit number.
 * The first move may be ANY square. Later moves must be legal knight moves.
 * The knight does not revisit squares. An OPEN tour (no return-to-start) counts.
 */
public class KnightTourGame {
    public static final String READY = "READY";
    public static final String IN_PROGRESS = "IN PROGRESS";
    public static final String STUCK = "STUCK";
    public static final String COMPLETE = "TOUR COMPLETE";

    private final int size;
    private final int[][] board;
    private final int[] currPos;
    private final List<KnightPosition> path = new ArrayList<>();

    public KnightTourGame(int size) {
        if (size < 1 || size > 12) throw new IllegalArgumentException("Board must be 1..12");
        this.size = size;
        this.board = new int[size][size];
        currPos = new int[2];
    }

    public int getSize() { return size; }
    public int getMoveCount() { return path.size(); }
    public KnightPosition getCurrent() { return path.isEmpty() ? null : path.get(path.size() - 1); }
    public List<KnightPosition> getPath() {
        return Collections.unmodifiableList(new ArrayList<>(path));
    }
    public int[][] snapshot() {
        int[][] result = new int[size][size];
        for (int r = 0; r < size; r++) System.arraycopy(board[r], 0, result[r], 0, size);
        return result;
    }
    public void reset() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) board[r][c] = 0;
        }
        path.clear();
        currentPos[0] = 0;
        currentPos[1] = 0;
    }

    /** TODO 1 (3 points): bounds, unvisited, and knight L-shaped movement.
     *  With an empty path, any in-bounds square is a legal first move. */
    public boolean isLegalMove(int row, int col) {
        if (row < 0 || row > size-1 || col < 0 || col > size-1) {
            return false;
        }
        //Is this not just board[row][col] != 0?
        if (path.contains(new KnightPosition(row, col))) {
            return false;
        }
        
        if ( Math.abs(currPos[0] - row) == 2 && Math.abs(currPos[1] - col) == 1 ) {
            return true;
        }
        else if ( Math.abs(currPos[0] - row) == 1 && Math.abs(currPos[1] - col) == 2 ) {
            return true;
        }
        return false;
    }

    /** TODO 2 (3 points): if legal, mark its visit number and append to path.
     *  Return true on success; invalid moves must NOT change the game. */
    public boolean move(int row, int col) {
        if (!isLegalMove(row,col)) {
            return false;
        }

        path.add(new KnightPosition(row,col));
        currentPos[0] = row;
        currentPos[1] = col; 
        return true;
    }

    /** TODO 3 (2 points): undo the last move and allow that square to be reused.
     *  Return false if no move exists; don't clear any earlier visits. */
    public boolean undo() {
        if (path.isEmpty()) {
            return false;
        }

        path.remove(path.size()-1);
        return true;
    }

    /** TODO 4 (2 points): list all currently legal destinations in ROW-MAJOR
     *  order (row 0, left-to-right, then row 1, ...). No duplicates. */
    public List<KnightPosition> legalMoves() {
        List<KnightPosition> moves = new ArrayList<>();

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!path.contains(new KnightPosition(r, c))) {
                    moves.add(new KnightPosition(r, c));
                }
            }
        }

        return moves;
    }

    /** TODO 5 (2 points): exactly one of READY / IN PROGRESS / STUCK /
     *  TOUR COMPLETE. Check complete BEFORE testing for a stuck knight. */
    public String getStatus() {
        if(path.isEmpty()){
            return READY;
        }
        if(path.size() == size * size){
            return COMPLETE;
        }
        if(legalMoves.isEmpty()){
            return STUCK;
        }
        return IN_PROGRESS;
    }

    /** TODO 6 (3 points): try importing a route. Each coordinate must be a
     *  legal next move, starting from an EMPTY board. Invalid input must leave
     *  the CURRENT board unchanged. A valid empty route clears the board.
     *  Hint: validate on a temporary KnightTourGame first. */
    public boolean playRoute(List<KnightPosition> route) {
        return false;
    }
}
