import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] arr = br.readLine().split(" ");
        int N = Integer.parseInt(arr[0]);
        int M = Integer.parseInt(arr[1]);

        String[] answer = br.readLine().split(" ");
        int[] sum = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            sum[i] = sum[i - 1] + Integer.parseInt(answer[i - 1]);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < M; i++) {
            String[] range = br.readLine().split(" ");
            int A = Integer.parseInt(range[0]);
            int B = Integer.parseInt(range[1]);

            int total = sum[B] - sum[A - 1];

            sb.append(total).append('\n');
        }

        System.out.print(sb);
    }
}