import java.io.*;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] arr = br.readLine().split(" ");
        int A = Integer.parseInt(arr[0]);
        int B = Integer.parseInt(arr[1]);

        String[] arrA = br.readLine().split(" ");
        String[] arrB = br.readLine().split(" ");
        int[] aA = new int[A];
        int[] bB = new int[B];

        for (int i = 0; i < A; i++) {
            aA[i] = Integer.parseInt(arrA[i]);
        }
        for (int i = 0; i < B; i++) {
            bB[i] = Integer.parseInt(arrB[i]);
        }
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

        for (int i = 0; i < A; i++) {
            s1.add(aA[i]);
        }
        for (int i = 0; i < B; i++) {
            s2.add(bB[i]);
        }
        Set<Integer> original = new HashSet<>(s1);
        s1.removeAll(s2);
        s2.removeAll(original);

        System.out.println(s1.size() + s2.size());
    }
}