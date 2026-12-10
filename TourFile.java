import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** PROVIDED: read/write a route of zero-based row,col pairs. */
public final class TourFile {
    private TourFile() { }

    public static List<KnightPosition> read(Path file) throws IOException {
        List<KnightPosition> route = new ArrayList<>();
        try (BufferedReader in = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            int number = 0;
            while ((line = in.readLine()) != null) {
                number++;
                String content = line.split("#", 2)[0].trim();
                if (content.isEmpty()) continue;
                String[] parts = content.split(",", -1);
                if (parts.length != 2) throw new IOException("Line " + number + ": expected row,col");
                try {
                    int row = Integer.parseInt(parts[0].trim());
                    int col = Integer.parseInt(parts[1].trim());
                    route.add(new KnightPosition(row, col));
                } catch (NumberFormatException ex) {
                    throw new IOException("Line " + number + ": expected integer coordinates", ex);
                }
            }
        }
        return route;
    }

    public static void write(Path file, List<KnightPosition> route) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("# Knight's Tour: row,col (zero-based)");
        for (KnightPosition p : route) lines.add(p.row + "," + p.col);
        Files.write(file, lines, StandardCharsets.UTF_8);
    }
}
