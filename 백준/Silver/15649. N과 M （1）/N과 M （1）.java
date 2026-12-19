import java.util.Scanner;

public class Main {
    static int n, m;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        pick("", 0);
        System.out.print(sb);
    }

    static void pick(String numbers, int count) {
        if (count == m) {
            sb.append(numbers.trim()).append('\n');
            return;
        }

        for (int i = 1; i <= n; i++) {
            if (!numbers.contains(String.valueOf(i))) {
                pick(numbers + i + " ", count + 1);
            }
        }
    }
}