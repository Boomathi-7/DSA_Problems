import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		for (int i = 0; i < n; i++){
		    int x = scan.nextInt();
		    int y = scan.nextInt();
		    int k = scan.nextInt();
		    int a = x;
		    int b = y;
		    while (b != 0){
		        int temp = b;
		        b = a % b;
		        a = temp;
		    }
		    int gcd = a;
		    if (k == 1){
		        System.out.println(gcd + Math.min(x, y));
		    }
		    else{
		        System.out.println(2*gcd);
		    }
		}
	}
}
