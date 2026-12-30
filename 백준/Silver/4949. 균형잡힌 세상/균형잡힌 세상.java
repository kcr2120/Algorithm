import java.io.*;
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            String str = br.readLine();
            if (str.equals(".")) {
                break;
            }
            Deque<Character> stack = new ArrayDeque<>();
            boolean correct = true;

            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);

                if (ch == '(' || ch == '[') {
                    stack.push(ch);
                } else if (ch == ')' || ch == ']') {
                    if (stack.isEmpty()) {
                        correct = false;
                        break;
                    }
                    char open = stack.pop();
                    if ((ch == ')' && open != '(') ||
                            (ch == ']' && open != '[')) {
                        correct = false;
                        break;
                    }
                }
            }
            if (!stack.isEmpty()) {
                correct = false;
            }
            sb.append(correct ? "yes" : "no").append('\n');
        }
        System.out.println(sb);
    }
}