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
		    int[] arr = new int[n];
		    for (int i = 0; i < n; i++){
		        arr[i] = scan.nextInt();
		    }
		    String ans = "YES";
		    Arrays.sort(arr);
		    for (int i = 0; i < n-1; i++){
		        if (arr[i+1] - arr[i] > 1){
		            ans = "NO";
		            break;
		        }
		    }
		    System.out.println(ans);
		}
	}
}
