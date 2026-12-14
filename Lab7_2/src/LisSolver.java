public class LisSolver {
    public static int[] find_lis(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            return new int[0];
        }

        int[] tails = new int[n];
        int[] tails_index = new int[n];
        int[] prev_index = new int[n];
        int max_len = 0;

        for (int i = 0; i < n; i++) {
            int pos = lower_bound(tails, max_len, arr[i]);

            tails[pos] = arr[i];
            tails_index[pos] = i;
            prev_index[i] = (pos > 0) ? tails_index[pos - 1] : -1;

            if (pos == max_len) {
                max_len++;
            }
        }

        return restore_sequence(arr, tails_index, prev_index, max_len);
    }

    private static int lower_bound(int[] arr, int size, int target) {
        int left = 0;
        int right = size;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    private static int[] restore_sequence(int[] arr, int[] tails_index, int[] prev_index, int max_len) {
        int[] result = new int[max_len];
        int cur_index = tails_index[max_len - 1];

        for (int i = max_len - 1; i >= 0; i--) {
            result[i] = arr[cur_index];
            cur_index = prev_index[cur_index];
        }

        return result;
    }
}