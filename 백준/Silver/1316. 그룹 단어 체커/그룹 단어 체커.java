import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int count = 0;

        for (int i = 0; i < n; i++) {
            String word = br.readLine();
            boolean[] visited = new boolean[26];
            boolean isGroup = true;

            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);

                if (j > 0 && ch == word.charAt(j - 1)) {
                    continue;
                }
                if (visited[ch - 'a'] == true) {
                    isGroup = false;
                    break;
                } else {
                    visited[ch - 'a'] = true;
                }
            }
            if (isGroup == true) {
                count++;
            }
        }

        System.out.println(count);
    }
}