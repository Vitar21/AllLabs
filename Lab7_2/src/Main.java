import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String input_path = "lis-input.txt";
        String output_path = "lis-output.txt";

        int[] arr = FileIO.read_array(input_path);
        int[] lis = LisSolver.find_lis(arr);
        FileIO.write_result(output_path, lis);
    }
}