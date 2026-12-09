import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int[] num = new int[n];
        String[] name = new String[n];

        for (int i = 0; i < n; i++) {
            String[] a = br.readLine().split(" ");
            num[i] = Integer.parseInt(a[0]);
            name[i] = a[1];
        }
        StringBuilder sb = new StringBuilder();

        for (int age = 1; age <= 200; age++) {
            for (int i = 0; i < n; i++) {
                if (num[i] == age) {
                    sb.append(num[i]).append(" ").append(name[i]).append("\n");
                }
            }
        }

        System.out.println(sb);

    }
}