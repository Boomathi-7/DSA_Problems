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
		    int first = scan.nextInt();
		    int second = scan.nextInt();
		    if (first == second){
		        System.out.println("ANY");
		    }
		    else if (first < second){
		        System.out.println("FIRST");
		    }
		    else{
		        System.out.println("SECOND");
		    }
		}
	}
}
