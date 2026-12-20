import java.util.Scanner;

public class Main {
    static int n, m;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        pick("", 0, 1);
        System.out.print(sb);
    }

    static void pick(String numbers, int count, int start) {
        if (count == m) {
            sb.append(numbers.trim()).append('\n');
            return;
        }

        for (int i = start; i <= n; i++) {
            pick(numbers + i + " ", count + 1, i + 1);
        }
    }
}