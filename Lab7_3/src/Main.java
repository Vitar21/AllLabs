import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    private static final String INPUT_FILE = "lcs-input.txt";

    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader(INPUT_FILE))) {
            String first = reader.readLine();
            String second = reader.readLine();

            if (first == null) first = "";
            if (second == null) second = "";

            int result = LCS_searcher.findLcsLength(first, second);
            System.out.println(result);
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла " + INPUT_FILE + ": " + e.getMessage());
        }
    }
}