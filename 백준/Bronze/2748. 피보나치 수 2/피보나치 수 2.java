import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        System.out.println(f(n));

    }
    public static long f(int n) {
        if (n <= 1) return n;

        long a = 0;
        long b = 1;
        long k = 0;

        for (int i = 2; i <= n; i++) {
            k = a + b;
            a = b;
            b = k;

        }
        return k;
    }
}