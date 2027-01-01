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
		    int a = scan.nextInt();
		    int b = scan.nextInt();
		    int c = scan.nextInt();
		    int max = (a>b && a>c) ? a : (b>c ? b : c);
		    int min = (a<b && a<c) ? a : (b<c ? b : c);
		    System.out.println(a+b+c-max-min);
		}
	}
}
