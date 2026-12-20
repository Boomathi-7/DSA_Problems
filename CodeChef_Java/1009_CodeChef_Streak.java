import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }
            
            int addyMax = 0;
            int omMax = 0;
            int addy = 0;
            int om = 0;
            for (int i = 0; i < n; i++){
                if (b[i] == 0){
                    addy = 0;
                }
                else if (b[i] >= 1){
                    addy++;
                }
                
                if (a[i] == 0){
                    om = 0;
                }
                else if (a[i] >= 1){
                    om++;
                }
                
                if (addy > addyMax){
                    addyMax = addy;
                }
                
                if (om > omMax){
                    omMax = om;
                }
            }
                
            if (addyMax == omMax){
                System.out.println("Draw");
            }
            else if (addyMax > omMax){
                System.out.println("Addy");
            }
            else{
                System.out.println("Om");
            }
        }
    }
}
