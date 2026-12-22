import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt();
        while (t-- > 0){
            int n = scan.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++){
                a[i] = scan.nextInt();
            }
            
            int count = 1;
            for (int i = 1; i < n; i++){
                if (a[i] != a[i-1]){
                    count++;
                }
            }
            System.out.println(count);
        }
    }
}
