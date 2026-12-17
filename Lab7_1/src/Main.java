import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String inputFile = "roguelike-input.csv";
        String outputFile = "roguelike-output.txt";

        try {
            int[][] grid = FileHelper.readGrid(inputFile);
            Result result = RoguelikeSolver.solve(grid);
            FileHelper.writeResult(outputFile, result);

            System.out.println("Максимум монет: " + result.maxCoins);
            System.out.println("Путь: " + result.path);
        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлами: " + e.getMessage());
        }
    }
}