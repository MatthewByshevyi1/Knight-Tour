import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashSet;
import java.util.Set;

/** PROVIDED: board rendering and mouse coordinates; no GUI work required. */
public class KnightBoardPanel extends JPanel {
    private final KnightTourGame game;
    private final Runnable onChange;
    private boolean showLegal = true;

    public KnightBoardPanel(KnightTourGame game, Runnable onChange) {
        this.game = game;
        this.onChange = onChange;
        setPreferredSize(new Dimension(540, 540));
        addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int n = game.getSize();
                int side = Math.min(getWidth(), getHeight()) - 16;
                int x0 = (getWidth() - side) / 2;
                int y0 = (getHeight() - side) / 2;
                if (e.getX() < x0 || e.getY() < y0 || e.getX() >= x0 + side || e.getY() >= y0 + side) return;
                // Use the same integer cell boundaries as paintComponent().
                int col = 0, row = 0;
                while (col < n - 1 && e.getX() >= x0 + (col + 1) * side / n) col++;
                while (row < n - 1 && e.getY() >= y0 + (row + 1) * side / n) row++;
                game.move(row, col);
                onChange.run();
                repaint();
            }
        });
    }

    public void setShowLegal(boolean value) { showLegal = value; repaint(); }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int n = game.getSize();
        int side = Math.min(getWidth(), getHeight()) - 16;
        int x0 = (getWidth() - side) / 2;
        int y0 = (getHeight() - side) / 2;
        int[][] steps = game.snapshot();
        Set<KnightPosition> legal = new HashSet<>(game.legalMoves());
        KnightPosition current = game.getCurrent();
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int x = x0 + c * side / n, x2 = x0 + (c + 1) * side / n;
                int y = y0 + r * side / n, y2 = y0 + (r + 1) * side / n;
                int w = x2 - x, h = y2 - y;
                boolean dark = ((r + c) % 2) == 1;
                g2.setColor(dark ? new Color(97, 120, 145) : new Color(231, 239, 245));
                g2.fillRect(x, y, w, h);
                if (steps[r][c] > 0) {
                    g2.setColor(new Color(249, 205, 125));
                    g2.fillRect(x + 2, y + 2, w - 4, h - 4);
                } else if (showLegal && current != null && legal.contains(new KnightPosition(r, c))) {
                    g2.setColor(new Color(163, 226, 181));
                    g2.fillOval(x + w/3, y + h/3, w/3, h/3);
                }
                if (steps[r][c] > 0) {
                    g2.setColor(new Color(31, 46, 69));
                    g2.setFont(getFont().deriveFont(Font.BOLD, Math.max(12f, (float)w / 3.8f)));
                    String s = String.valueOf(steps[r][c]);
                    java.awt.FontMetrics fm = g2.getFontMetrics();
                    g2.drawString(s, x + (w - fm.stringWidth(s)) / 2,
                            y + (h + fm.getAscent() - fm.getDescent()) / 2);
                }
            }
        }
        if (current != null) {
            int c = current.col, r = current.row;
            int x = x0 + c*side/n, x2 = x0 + (c+1)*side/n;
            int y = y0 + r*side/n, y2 = y0 + (r+1)*side/n;
            g2.setColor(new Color(16, 85, 163));
            g2.setStroke(new BasicStroke(4f));
            g2.drawRect(x+2, y+2, x2-x-4, y2-y-4);
        }
        g2.dispose();
    }
}
