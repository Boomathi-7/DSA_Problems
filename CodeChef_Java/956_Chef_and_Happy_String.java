import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            String s = scanner.next();
            int vowel = 0;
            boolean happy = false;
            for (int i = 0; i < s.length(); i++){
                if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){
                    vowel++;
                    if (vowel > 2){
                        happy = true;
                        break;
                    }
                }
                else{
                    vowel = 0;
                }
            }
            if (happy){
                System.out.println("Happy");
            }
            else{
                System.out.println("Sad");
            }
        }
    }
}
