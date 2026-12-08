import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] num = new String[6];
        num = br.readLine().split(" ");

        int[] arr = new int[6];
        int[] answer = new int[6];
        for (int i = 0; i < 6; i++) {
            arr[i] = Integer.parseInt(num[i]);
        }

        for (int i = 0; i <= 1; i++) {
            answer[i] = 1 - arr[i];
        }
        for (int i = 2; i <= 4; i++) {
            answer[i] = 2 - arr[i];
        }
        answer[5] = 8 - arr[5];

        for (int i = 0; i < 6; i++) {
            System.out.print(answer[i] + " ");
        }
    }
}