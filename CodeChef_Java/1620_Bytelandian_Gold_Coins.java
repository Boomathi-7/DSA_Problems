import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static long largest(long n){
        if (n <= 11){
            return n;
        }
        long x = largest(n/2) + largest(n/3) + largest(n/4);
        return Math.max(x, n);
    }
    
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		while (scan.hasNextLong()){
		    long n = scan.nextLong();
		    System.out.println(largest(n));
		}
	}
}
