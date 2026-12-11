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
        currPos[0] = 0;
        currPos[1] = 0;
    }

    /** TODO 1 (3 points): bounds, unvisited, and knight L-shaped movement.
     *  With an empty path, any in-bounds square is a legal first move. */
    public boolean isLegalMove(int row, int col) {
        if (row < 0 || row > size-1 || col < 0 || col > size-1) {
            return false;
        }
        
        if (board[row][col] != 0) {
            return false;
        }

        if (path.isEmpty()) {
            return true;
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

        board[row][col] = path.size() + 1;

        path.add(new KnightPosition(row,col));
        currPos[0] = row;
        currPos[1] = col; 
        return true;
    }

    /** TODO 3 (2 points): undo the last move and allow that square to be reused.
     *  Return false if no move exists; don't clear any earlier visits. */
    public boolean undo() {
        if (path.isEmpty()) {
            return false;
        }

        KnightPosition last = path.get(path.size()-1);
        board[last.getRow()][last.getCol()] = 0;

        path.remove(path.size()-1);
        currPos[0] = path.get(path.size()-1).getRow();
        currPos[1] = path.get(path.size()-1).getCol();

        return true;
    }

    /** TODO 4 (2 points): list all currently legal destinations in ROW-MAJOR
     *  order (row 0, left-to-right, then row 1, ...). No duplicates. */
    public List<KnightPosition> legalMoves() {
        List<KnightPosition> moves = new ArrayList<>();

        moves.add(new KnightPosition(currPos[0]-2, currPos[1]-1));
        moves.add(new KnightPosition(currPos[0]-2, currPos[1]+1));
        moves.add(new KnightPosition(currPos[0]-1, currPos[1]+2));
        moves.add(new KnightPosition(currPos[0]-1, currPos[1]-2));
        moves.add(new KnightPosition(currPos[0]+1, currPos[1]+2));
        moves.add(new KnightPosition(currPos[0]+1, currPos[1]-2));
        moves.add(new KnightPosition(currPos[0]+2, currPos[1]+1));
        moves.add(new KnightPosition(currPos[0]+2, currPos[1]-1));

        for (int i = 0; i < moves.size(); i++) {
            KnightPosition k = moves.get(i);

            if (!isLegalMove(k.getRow(),k.getCol())) {
                moves.remove(k);
                i--;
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
        if(legalMoves().isEmpty()){
            return STUCK;
        }
        return IN_PROGRESS;
    }

    /** TODO 6 (3 points): try importing a route. Each coordinate must be a
     *  legal next move, starting from an EMPTY board. Invalid input must leave
     *  the CURRENT board unchanged. A valid empty route clears the board.
     *  Hint: validate on a temporary KnightTourGame first. */
    public boolean playRoute(List<KnightPosition> route) {
        reset();

        int time = 0;
        for (KnightPosition k : route) {
            if (time == 0) {
                if (legalMoves().contains(k)) {
                    move(k.getRow(),k.getCol());
                }
                else {
                    return false;
                }
            }

            if (isLegalMove(k.getRow(),k.getCol())) {
                move(k.getRow(),k.getCol());
            }
            else {
                reset();
                return false;
            }
        }
        return true;
    }
}
