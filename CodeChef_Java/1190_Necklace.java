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
		    int[] arr = new int[n];
		    int[] temp = new int[n];
		    for (int i = 0; i < n; i++){
		        arr[i] = scan.nextInt();
		        temp[i] = arr[i];
		    }
		    
		    for (int i = 0; i < n-k; i++){
		        arr[i] = arr[i+k];
		    }
		    
		    for (int i = n-k; i < n; i++){
		        arr[i] = temp[i-n+k];
		    }
		    
		    for (int i = 0; i < n; i++){
		        System.out.print(arr[i] + " ");
		    }
		    System.out.println();
		}
	}
}
