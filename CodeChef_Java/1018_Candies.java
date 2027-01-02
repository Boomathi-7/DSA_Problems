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
		    int[] arr = new int[n*2];
		    for (int i = 0; i < n*2; i++){
		        arr[i] = scan.nextInt();
		    }
		    Arrays.sort(arr);
		    boolean distinct = true;
		    for (int i = 1; i < n*2-1; i++){
		        if (arr[i-1] == arr[i] && arr[i] == arr[i+1]){
		            distinct = false;
		            break;
		        }
		    }
		    if (distinct){
		        System.out.println("Yes");
		    }
		    else{
		        System.out.println("No");
		    }
		}
	}
}
