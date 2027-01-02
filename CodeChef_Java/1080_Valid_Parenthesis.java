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
		    boolean isValid = true;
		    if (s.length() == 0 || s.length() % 2 != 0){
		        isValid = false;
		    }
		    
		    Stack<Character> stack = new Stack<>();
		    for (char c: s.toCharArray()){
		        if (c == '('){
		            stack.push(')');
		        }
		        else{
		            if (stack.isEmpty() || stack.pop() != c){
		                isValid = false;
		                break;
		            }
		        }
		    }
		    if (isValid && stack.isEmpty()){
		        System.out.println(1);
		    }
		    else{
		        System.out.println(0);
		    }
		}
	}
}
