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



//Prime Factorization with Multiplicity
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 2; i*i <= n; i++){
            int count = 0;
            while (n % i == 0){
                count++;
                n /= i;
            }
            if (count > 0){
                System.out.println(i + "->" + count);
            }
        }
        if (n > 1){
            System.out.println(n + "->1");
        }
    }
}
