import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileHelper {

    public static int[][] readGrid(String fileName) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(fileName));
        lines.removeIf(line -> line.trim().isEmpty());

        int rows = lines.size();
        int cols = lines.get(0).trim().split(";").length;
        int[][] grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            String[] parts = lines.get(i).trim().split(";");
            for (int j = 0; j < cols; j++) {
                grid[i][j] = Integer.parseInt(parts[j].trim());
            }
        }
        return grid;
    }

    public static void writeResult(String fileName, Result result) throws IOException {
        String output = result.maxCoins + System.lineSeparator() + result.path;
        Files.writeString(Path.of(fileName), output);
    }
}