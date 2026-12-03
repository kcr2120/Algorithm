import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int[] x = new int[3];
        int[] y = new int[3];
        String answer = "";
        for (int i = 0; i < 3; i++) {
            String[] a = br.readLine().split(" ");

            x[i] = Integer.parseInt(a[0]);
            y[i] = Integer.parseInt(a[1]);
        }

        Arrays.sort(x);
        Arrays.sort(y);

        if (x[0] == x[1]) {
            answer += x[2] + " ";
        } else if (x[1] == x[2]) {
            answer += x[0] + " ";
        }
        if (y[0] == y[1]) {
            answer += y[2] + "";
        } else if (y[1] == y[2]) {
            answer += y[0] + "";
        }
        System.out.println(answer);
    }
}