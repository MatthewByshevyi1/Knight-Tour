import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/** PROVIDED: interactive board, buttons, loading and saving text routes. */
public class KnightTourMain {
    private KnightTourMain() { }

    public static void main(String[] args) {
        int n = 5;
        if (args.length > 0) {
            try { n = Integer.parseInt(args[0]); }
            catch (NumberFormatException e) { System.err.println("Usage: java KnightTourMain [boardSize 1..12]"); return; }
        }
        if (n < 1 || n > 12) { System.err.println("Board size must be 1..12"); return; }
        final int size = n;
        SwingUtilities.invokeLater(() -> createAndShow(size));
    }

    private static void createAndShow(int size) {
        KnightTourGame game = new KnightTourGame(size);
        JFrame frame = new JFrame("Knight's Tour - " + size + " x " + size);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(8, 8));
        JLabel status = new JLabel();
        Runnable refresh = () -> status.setText("Moves " + game.getMoveCount() + "/" + (size*size)
                + "    Status: " + game.getStatus() + "    (blue outline = current square)");
        KnightBoardPanel board = new KnightBoardPanel(game, refresh);
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));

        JButton undo = new JButton("Undo");
        undo.addActionListener(e -> { game.undo(); refresh.run(); board.repaint(); });
        JButton reset = new JButton("Reset");
        reset.addActionListener(e -> { game.reset(); refresh.run(); board.repaint(); });
        JButton solve = new JButton("Solve Route");
        solve.addActionListener(e -> { 
            List<KnightPosition> solution = game.solveRoute();
            if (solution == null) {
                JOptionPane.showMessageDialog(frame,"No complete tour could be found from the current position.");
            } else {
                game.playRoute(solution);
            }
            refresh.run();
            board.repaint();
        });
        JButton load = new JButton("Load route");
        load.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser("data");
            if (chooser.showOpenDialog(frame) != JFileChooser.APPROVE_OPTION) return;
            try {
                List<KnightPosition> steps = TourFile.read(chooser.getSelectedFile().toPath());
                if (!game.playRoute(steps)) {
                    JOptionPane.showMessageDialog(frame, "Invalid knight's route for this board. Board unchanged.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Cannot read route: " + ex.getMessage());
            }
            refresh.run(); board.repaint();
        });
        JButton save = new JButton("Save route");
        save.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser("data");
            if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) return;
            try { TourFile.write(chooser.getSelectedFile().toPath(), game.getPath()); }
            catch (Exception ex) { JOptionPane.showMessageDialog(frame, "Cannot save route: " + ex.getMessage()); }
        });
        JCheckBox hint = new JCheckBox("Show legal moves", true);
        hint.addActionListener(e -> board.setShowLegal(hint.isSelected()));
        controls.add(undo); controls.add(reset); controls.add(solve); controls.add(load); controls.add(save); controls.add(hint);
        frame.add(controls, BorderLayout.NORTH);
        frame.add(board, BorderLayout.CENTER);
        frame.add(status, BorderLayout.SOUTH);
        refresh.run();
        frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
    }
}
