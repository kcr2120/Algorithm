import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int count = 1;
        int range = 1;

        while (n > range) {
            count++;
            range += count;
        }
        int location = n - (range - count);
        
        if (count % 2 == 0) {
            System.out.println(location + "/" + (count - location + 1));
        } else {
            System.out.println((count - location + 1) + "/" + location);
        }    
    }
}