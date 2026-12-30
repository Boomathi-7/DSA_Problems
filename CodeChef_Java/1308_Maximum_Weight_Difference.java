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
		    int k = scan.nextInt();
		    int[] w = new int[n];
		    for (int i = 0; i < n; i++){
		        w[i] = scan.nextInt();
		    }
		    Arrays.sort(w);
		    int count = Math.min(k, n-k);
		    int sum = 0;
		    for (int i = count; i < n; i++){
		        sum += w[i];
		    }
		    for (int i = 0; i < count; i++){
		        sum -= w[i];
		    }
		    System.out.println(sum);
		}
	}
}
