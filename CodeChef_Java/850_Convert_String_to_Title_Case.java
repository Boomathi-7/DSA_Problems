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
		    String[] words = s.split(" ");
		    StringBuilder sb = new StringBuilder();
		    for (String word: words){
		        if (word.equals(word.toUpperCase())){
		            sb.append(word);
		        }
		        else{
		            String converted = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
		            sb.append(converted);
		        }
		        sb.append(" ");
		    }
		    System.out.println(sb.toString());
		}
	}
}
