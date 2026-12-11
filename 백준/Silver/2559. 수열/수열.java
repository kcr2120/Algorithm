import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] arr = br.readLine().split(" ");
        int N = Integer.parseInt(arr[0]);
        int M = Integer.parseInt(arr[1]);

        String[] arr2 = br.readLine().split(" ");
        int[] sum = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            sum[i] = sum[i - 1] + Integer.parseInt(arr2[i - 1]);
        }
        int max = sum[M];

        for (int i = M; i <= N; i++) {
            int total = sum[i] - sum[i - M];

            if (total > max) {
                max = total;
            }
        }
        System.out.println(max);
    }
}