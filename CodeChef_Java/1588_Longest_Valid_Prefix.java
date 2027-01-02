import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int t = scan.nextInt();
		scan.nextLine();
		while (t-- > 0){
		    String s = scan.nextLine();
		    int balance = 0;
		    int ans = 0;
		    for (int i = 0; i < s.length(); i++){
		        if (s.charAt(i) == '<'){
		            balance++;
		        }
		        else{
		            balance--;
		        }
		        if (balance < 0){
		            break;
		        }
		        else if (balance == 0){
		            ans = i+1;
		        }
		    }
		    System.out.println(ans);
		}
	}
}
