import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextDouble()) {
            double a = scanner.nextDouble();
            NodeSearch searcher = new NodeSearch();
            double x = searcher.search(a);

            System.out.printf("%.6f%n", x);
        }

        scanner.close();
    }
}