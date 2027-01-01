import java.io.*;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 1; i <= N; i++) {
            queue.addLast(i);
        }
        while (queue.size() > 1) {
            queue.removeFirst();

            int card = queue.removeFirst();
            queue.addLast(card);
        }
        System.out.println(queue.peekFirst());
    }
}