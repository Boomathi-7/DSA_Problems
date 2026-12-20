import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        if (x % 2 != 0){
            x++;
        }
        for (int i = x; i <= y; i += 2){
            System.out.print(i + " ");
        }
    }
}
