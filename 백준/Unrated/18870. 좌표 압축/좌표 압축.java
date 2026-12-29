import java.io.*;
import java.util.Arrays;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        HashSet<Integer> set = new HashSet<>();
        String[] arr = br.readLine().split(" ");
        int[] answer = new int[N];
        for (int i = 0; i < N; i++) {
            answer[i] = Integer.parseInt(arr[i]);
            set.add(answer[i]);
        }
        Integer[] sorted = set.toArray(new Integer[0]);
        Arrays.sort(sorted);

        for (int i = 0; i < N; i++) {
            answer[i] = Arrays.binarySearch(sorted, answer[i]);
        }
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < N; i++) {
            sb.append(answer[i]).append(' ');
        }
        System.out.println(sb);
    }
}