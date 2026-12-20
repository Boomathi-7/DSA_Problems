import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0){
            System.out.println("NO");
            return;
        }
        while (n > 1){
            if (n % 2 != 0){
                System.out.println("NO");
                return;
            }
            n /= 2;
        }
        System.out.println("YES");
    }
}
