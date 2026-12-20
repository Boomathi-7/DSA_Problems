import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = 1;
        for (int i = 1; i <= n; i++){
            for (int j = temp; j >= 1; j--){
                System.out.print(j);
            }
            temp++;
            System.out.println();
        }
    }
}
