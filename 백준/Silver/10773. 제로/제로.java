import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine());
        int[] stack = new int[k];
        int size = 0;
        long sum = 0;

        for (int i = 0; i < k; i++) {
            int x = Integer.parseInt(br.readLine());

            if (x == 0) {
                sum -= stack[--size];
            } else {
                stack[size++] = x;
                sum += x;
            }
        }
        System.out.println(sum);
    }
}