import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FileIO {
    public static int[] read_array(String file_path) throws IOException {
        File input_file = new File(file_path);

        try (Scanner in = new Scanner(input_file)) {
            if (!in.hasNextInt()) {
                return new int[0];
            }

            int n = in.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = in.nextInt();
            }

            return arr;
        }
    }

    public static void write_result(String file_path, int[] lis) throws IOException {
        File output_file = new File(file_path);

        try (PrintWriter out = new PrintWriter(output_file)) {
            out.println(lis.length);
            for (int i = 0; i < lis.length; i++) {
                if (i > 0) {
                    out.print(" ");
                }
                out.print(lis[i]);
            }
            out.println();
        }
    }
}