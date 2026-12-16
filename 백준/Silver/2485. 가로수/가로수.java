import java.io.*;

public class Main {
    static int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int first = Integer.parseInt(br.readLine());
        int prev = first;
        int gap = 0;

        for (int i = 1; i < n; i++) {
            int curr = Integer.parseInt(br.readLine());

            gap = gcd(gap, curr - prev);
            prev = curr;
        }

        int total = (prev - first) / gap + 1;

        System.out.println(total - n);
    }
}