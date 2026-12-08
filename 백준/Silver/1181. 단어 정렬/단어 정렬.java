import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        String[] words = new String[n];

        for (int i = 0; i < n; i++) {
            words[i] = br.readLine();
        }

        Arrays.sort(words);

        for (int len = 1; len <= 50; len++) {
            for (int i = 0; i < n; i++) {
                if (i > 0 && words[i].equals(words[i - 1])) {
                    continue;
                }

                if (words[i].length() == len) {
                    System.out.println(words[i]);
                }
            }
        }
    }
}