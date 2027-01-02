import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int d = scan.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++){
		    arr[i] = scan.nextInt();
		}
		Arrays.sort(arr);
		int count = 0;
		int i = 0;
		while (i < n-1){
		    if (arr[i+1] - arr[i] <= d){
		        count++;
		        i += 2;
		    }
		    else{
		        i++;
		    }
		    
		}
		System.out.println(count);
	}
}
