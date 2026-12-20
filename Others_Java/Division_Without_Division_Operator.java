import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
        int res = 0;
        while (n >= d){
            res++;
            n -= d;
        }
        System.out.println(res);
    }
}
