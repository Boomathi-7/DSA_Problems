import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            long[] s = new long[n];
            for (int i = 0; i < n; i++) {
                s[i] = scanner.nextLong();
            }
            Arrays.sort(s);
            long min = s[1] - s[0];
            for (int i = 2; i < n; i++){
                if (s[i] - s[i-1] < min){
                    min = s[i] - s[i-1];
                }
            }
            System.out.println(min);
        }
    }
}
