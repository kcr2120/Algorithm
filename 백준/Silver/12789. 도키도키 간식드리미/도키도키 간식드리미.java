import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        Deque<Integer> stack = new ArrayDeque<>();
        int order = 1;

        for (int i = 0; i < n; i++) {
            int number = Integer.parseInt(st.nextToken());

            if (number == order) {
                order++;
            } else {
                stack.push(number);
            }
            while (!stack.isEmpty() && stack.peek() == order) {
                stack.pop();
                order++;
            }
        }

        if (order == n + 1) {
            System.out.println("Nice");
        } else {
            System.out.println("Sad");
        }
    }
}