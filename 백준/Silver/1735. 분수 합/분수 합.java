import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] arr = br.readLine().split(" ");
        long a = Long.parseLong(arr[0]);
        long b = Long.parseLong(arr[1]);

        String[] arr2 = br.readLine().split(" ");
        long c = Long.parseLong(arr2[0]);
        long d = Long.parseLong(arr2[1]);

        long num = a * lcm(b, d) / b + c * lcm(b, d) / d;
        long denominator = lcm(b, d);
        long g = gcd(num, denominator);

        System.out.println(num / g + " " + denominator / g);
    }

    public static long gcd(long b, long d) {
        while (b != 0 && d != 0) {
            long temp = b % d;
            b = d;
            d = temp;
        }
        return b;
    }

    public static long lcm(long b, long d) {
        return (b / gcd(b, d)) * d;
    }
}