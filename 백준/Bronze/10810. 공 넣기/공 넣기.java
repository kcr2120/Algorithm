import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] a = br.readLine().split(" ");

        int N = Integer.parseInt(a[0]);
        int M = Integer.parseInt(a[1]);

        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = 0;
        }

        for (int i = 0; i < M; i++) {
            String[] b = br.readLine().split(" ");
            int x = Integer.parseInt(b[0]);
            int y = Integer.parseInt(b[1]);
            int k = Integer.parseInt(b[2]);

            for (int j = x; j <= y; j++) {
                arr[j - 1] = k;
            }
        }
        String answer = "";
        for (int i = 0; i < arr.length; i++) {
            answer += arr[i] + " ";
        }
        System.out.println(answer);
    }

}

