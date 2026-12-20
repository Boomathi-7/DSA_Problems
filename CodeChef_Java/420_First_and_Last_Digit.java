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
		    int first = x % 10;
		    int last = 0;
		    while (x != 0){
		        last = x;
		        x /= 10;
		    }
		    System.out.println(first + last);
		}

	}
}
