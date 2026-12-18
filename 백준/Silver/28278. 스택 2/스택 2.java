import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] stack = new int[n];
        int size = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            String command = br.readLine();

            switch (command.charAt(0)) {
                case '1':
                    stack[size++] = Integer.parseInt(command.substring(2));
                    break;
                case '2':
                    sb.append(size == 0 ? -1 : stack[--size]).append('\n');
                    break;
                case '3':
                    sb.append(size).append('\n');
                    break;
                case '4':
                    sb.append(size == 0 ? 1 : 0).append('\n');
                    break;
                case '5':
                    sb.append(size == 0 ? -1 : stack[size - 1]).append('\n');
                    break;
            }
        }
        System.out.print(sb);
    }
}