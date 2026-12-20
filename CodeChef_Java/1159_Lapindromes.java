import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scan = new Scanner(System.in);
		int t = scan.nextInt();
		scan.nextLine();
		while (t-- > 0){
		    String s = scan.nextLine();
		    int n = s.length();
		    int mid = n/2;
		    String left = "";
		    String right = "";
		    if (n % 2 == 0){
		        for (int i = 0; i < mid; i++){
		            left += s.charAt(i);
		        }
		        for (int j = mid; j < n; j++){
		            right += s.charAt(j);
		        }
		    }
		    else{
		        for (int i = 0; i < mid; i++){
		            left += s.charAt(i);
		        }
		        for (int j = mid+1; j < n; j++){
		            right += s.charAt(j);
		        }
		    }
		    
		    char[] left_str = left.toCharArray();
		    char[] right_str = right.toCharArray();
		    
		    Arrays.sort(left_str);
		    Arrays.sort(right_str);
		    
		    if (Arrays.equals(left_str, right_str)){
		        System.out.println("YES");
		    }
		    else{
		        System.out.println("NO");
		    }
		}
	}
}
