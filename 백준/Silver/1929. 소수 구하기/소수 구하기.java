import java.io.*;

public class Main {
    static boolean isPrime(long n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }

        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] arr = br.readLine().split(" ");

        int t = Integer.parseInt(arr[0]);
        int tt = Integer.parseInt(arr[1]);

        StringBuilder sb = new StringBuilder();

        for (int i = t; i <= tt; i++) {
            if (isPrime(i)) {
                sb.append(i).append('\n');
            }
        }

        System.out.print(sb);
    }
}