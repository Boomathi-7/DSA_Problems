import java.util.*;
import java.lang.*;
import java.io.*;
import java.math.BigDecimal;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		for (int i = 0; i < n; i++){
		    int x = scan.nextInt();
		    BigDecimal fact = BigDecimal.ONE;
		    for (int j = 2; j <= x; j++){
		        fact = fact.multiply(BigDecimal.valueOf(j));
		    }
		    System.out.println(fact);
		}
	}
}
