import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] arr = br.readLine().split(" ");
        int N = Integer.parseInt(arr[0]);
        int M = Integer.parseInt(arr[1]);

        HashSet<String> set = new HashSet<>();
        for (int i = 0; i < N; i++) {
            String S = br.readLine();
            set.add(S);
        }

        int count = 0;

        for (int i = 0; i < M; i++) {
            String word = br.readLine();

            if (set.contains(word)) {
                count++;
            }
        }

        System.out.println(count);
    }
}