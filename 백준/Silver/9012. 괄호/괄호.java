import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine());
        int[] arr = new int[2];

        for (int i = 0; i < k; i++) {
            String s = br.readLine();
            int count = 0;

            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == '(') {
                    count++;
                } else {
                    count--;
                }
                if (count < 0) break;
            }

            System.out.println(count == 0 ? "YES" : "NO");
        }
    }
}