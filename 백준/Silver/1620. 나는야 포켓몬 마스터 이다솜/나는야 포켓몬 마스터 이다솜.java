import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] arr = br.readLine().split(" ");
        int N = Integer.parseInt(arr[0]);
        int M = Integer.parseInt(arr[1]);
        HashMap<String, Integer> map = new HashMap<>();
        String[] pokemon = new String[N+1];

        for (int i = 1; i <= N; i++) {
           String name = br.readLine();

           map.put(name, i);
           pokemon[i] = name;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < M; i++) {
            String word = br.readLine();
            if (Character.isDigit(word.charAt(0))) {
                int num = Integer.parseInt(word);
                sb.append(pokemon[num]).append('\n');
            } else {
                sb.append(map.get(word)).append('\n');
            }
        }

        System.out.print(sb);
    }
}