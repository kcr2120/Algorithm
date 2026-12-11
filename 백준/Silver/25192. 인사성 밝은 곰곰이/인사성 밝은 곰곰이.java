import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int sum = 0;
        
        HashSet<String> greeted = new HashSet<>();

        for (int i = 0; i < n; i++) {
            String answer = br.readLine();

            if (answer.equals("ENTER")) {
                greeted.clear();
            } else {
                if (!greeted.contains(answer)) {
                    greeted.add(answer);
                    sum++;
                }
            }
        }

        System.out.println(sum);
    }
}