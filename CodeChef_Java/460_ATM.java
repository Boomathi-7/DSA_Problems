import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int amt = scan.nextInt();
		double bal = scan.nextDouble();
		if ((amt % 5 == 0) && (amt + 0.5 <= bal)){
		    double rem = bal - amt - 0.50;
		    System.out.printf("%.2f", rem);
		}
		else{
		    System.out.printf("%.2f", bal);
		}
	}
}
