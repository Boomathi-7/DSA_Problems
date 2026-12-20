import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        while (n % 2 == 0){
            System.out.print(2 + " ");
            n /= 2;
        }
        for (int i = 3; i*i <= n; i += 2){
            while (n % i == 0){
                System.out.print(i + " ");
                n /= i;
            }
        }
        if (n > 2){
            System.out.print(n);
        }
    }
}
