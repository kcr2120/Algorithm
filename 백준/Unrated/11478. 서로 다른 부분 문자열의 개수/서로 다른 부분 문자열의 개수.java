import java.io.*;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String arr = br.readLine();

        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < arr.length(); i++) {
            for (int j = i + 1; j <= arr.length(); j++) {
                set.add(arr.substring(i, j));
            }
        }
        System.out.println(set.size());
    }
}