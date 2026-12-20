import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = n;
        for (int i = 1; i <= n; i++){
            for (int j = n; j >= temp; j--){
                System.out.print(j);
            }
            temp--;
            System.out.println();
        }
    }
}
