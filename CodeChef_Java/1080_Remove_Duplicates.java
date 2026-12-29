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
		    int count = 1;
		    for (int i = 1; i < n; i++){
		        if (arr[i] != arr[i-1]){
		            count++;
		        }
		    }
		    System.out.println(count);
		    System.out.print(arr[0] + " ");
		    for (int i = 1; i < n; i++){
		        if (arr[i] != arr[i-1]){
		            System.out.print(arr[i] + " ");
		        }
		    }
		    System.out.println();
		}
	}
}
