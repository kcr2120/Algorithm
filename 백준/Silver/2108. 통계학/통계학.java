import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] num = new int[n];
        int sum = 0;
        int[] count = new int[8001];

        for (int i = 0; i < n; i++) {
            num[i] = Integer.parseInt(br.readLine());
            sum += num[i];
            count[num[i] + 4000]++;
        }
        Arrays.sort(num);

        int max = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] > max) {
                max = count[i];
            }
        }

        int mode = 0;
        int found = 0;

        for (int i = 0; i < count.length; i++) {
            if (count[i] == max) {
                mode = i - 4000;
                found++;

                if (found == 2) {
                    break;
                }
            }
        }

        System.out.println(Math.round((double) sum / n));
        System.out.println(num[n / 2]);
        System.out.println(mode);
        System.out.println(num[n - 1] - num[0]);
    }
}