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
		    int sum = 0;
		    while (x != 0){
		        sum += x % 10;
		        x /= 10;
		    }
		    System.out.println(sum);
		}

	}
}
