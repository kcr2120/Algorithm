import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            String[] a = br.readLine().split(" ");
            String answer = "";
            int N = Integer.parseInt(a[0]);
            int M = Integer.parseInt(a[1]);

            if (N == 0 && M == 0) {
                break;
            }

            if (M % N == 0) {
                answer = "factor";
                System.out.println(answer);
            }else if (N % M == 0) {
                answer = "multiple";
                System.out.println(answer);
            } else {
                answer = "neither";
                System.out.println(answer);
            }
        }

    }

}

