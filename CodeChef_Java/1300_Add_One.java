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
		    String s = scan.next();
		    char[] digits = s.toCharArray();
		    boolean incremented = false;
		    for (int i = digits.length-1; i >= 0; i--){
		        if (digits[i] == '9'){
		            digits[i] = '0';
		        }
		        else{
		            digits[i] += 1;
		            incremented = true;
		            break;
		        }
		    }
		    if (incremented == false){
		        int[] res = new int[digits.length + 1];
		        res[0] = 1;
		        for (int i = 1; i < res.length; i++){
		            res[i] = 0;
		        }
		        for (int j = 0; j < res.length; j++){
		            System.out.print(res[j]);
		        }
		    }
		    else{
		        for (int i = 0; i < digits.length; i++){
		            System.out.print(digits[i]);
		        }
		    }
		    System.out.println();
		}
	}
}
