import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int a = Integer.parseInt(br.readLine());

        String[] b = br.readLine().split(" ");
        int[] arr = new int[b.length];
        int total = 0;
        double avg = 0;
        for (int i = 0; i < b.length; i++) {
            arr[i] = Integer.parseInt(b[i]);
            total += arr[i];
        }
        Arrays.sort(arr);

        for (int i = 0; i < b.length; i++) {
            avg += (double) arr[i] / arr[arr.length-1] * 100;
        }
        avg /= arr.length;
        System.out.println(avg);
    }

}

