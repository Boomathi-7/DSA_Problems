import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            int alice = 0;
            int bob = 0;
            char server = 'A';
            for (int i = 0; i < s.length(); i++){
                if (s.charAt(i) == server){
                    if (server == 'A'){
                        alice++;
                    }
                    else{
                        bob++;
                    }
                }
                else{
                    if (server == 'A'){
                        server = 'B';
                    }
                    else{
                        server = 'A';
                    }
                }
            }
            System.out.println(alice + " " + bob);
        }
    }
}
