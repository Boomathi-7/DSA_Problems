import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		scan.nextLine();
		for (int i = 0; i < n; i++){
		    String hidden = scan.nextLine();
		    String guess = scan.nextLine();
		    String res = "";
		    for (int j = 0; j < 5; j++){
		        if (hidden.charAt(j) == guess.charAt(j)){
		            res += "G";
		        }
		        else{
		            res += "B";
		        }
		    }
		    System.out.println(res);
		}
	}
}
