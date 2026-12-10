import java.util.Objects;

/** Immutable, zero-based board coordinate. PROVIDED. */
public final class KnightPosition {
    public final int row;
    public final int col;

    public KnightPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getCol() {
        return col;
    }

    public int getRow() {
        return row;
    }

    public int[] getCord() {
        return new int[]{row,col};
    }

    @Override public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof KnightPosition)) return false;
        KnightPosition other = (KnightPosition) obj;
        return row == other.row && col == other.col;
    }
    @Override public int hashCode() { return Objects.hash(row, col); }
    @Override public String toString() { return "(" + row + "," + col + ")"; }
}
