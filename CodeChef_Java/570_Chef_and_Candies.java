import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner scan = new Scanner(System.in);
	    int t = scan.nextInt();
	    for (int i = 0; i < t; i++){
	        int n = scan.nextInt();
	        int x = scan.nextInt();
	        int rem = 0;
	        if (n <= x){
	            System.out.println(rem);
	        }
	        else{
	            rem = (n-x+3)/4;
	            System.out.println(rem);
	        }
	    }
	}
}
