import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		for (int i = 0; i < n; i++){
		    int x = scan.nextInt();
		    boolean isPrime = true;
		    if (x <= 1){
		        isPrime = false;
		    }
		    for (int j = 2; j < x; j++){
		        if (x % j == 0){
		            isPrime = false;
		            break;
		        }
		    }
		    
		    if (isPrime){
		        System.out.println("yes");
		    }
		    else{
		        System.out.println("no");
		    }
		}

	}
}
