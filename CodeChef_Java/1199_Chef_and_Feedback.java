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
		    if (s.contains("010") || s.contains("101")){
		        System.out.println("Good");
		    }
		    else{
		        System.out.println("Bad");
		    }
		}
	}
}
