import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		for(int i = 0; i < n; i++){
		    int len = scan.nextInt();
		    int[] arr = new int[len];
		    for (int j = 0; j < len; j++){
		        arr[j] = scan.nextInt();
		    }
		    int max = 0;
		    for (int k = 0; k < len; k++){
		        if (arr[k] > max){
		            max = arr[k];
		        }
		    }
		    System.out.println(max);
		}
	}
}
