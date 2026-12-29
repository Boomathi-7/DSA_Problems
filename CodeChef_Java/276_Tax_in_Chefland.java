import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int t = scan.nextInt();
		while (t-- > 0){
		    int n = scan.nextInt();
		    if (n > 100){
		        System.out.println(n-10);
		    }
		    else{
		        System.out.println(n);
		    }
		}
	}
}
