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
		    String jewel = scan.nextLine();
		    String stone = scan.nextLine();
		    int count = 0;
		    for (int i = 0; i < stone.length(); i++){
		        for (int j = 0; j < jewel.length(); j++){
		            if (stone.charAt(i) == jewel.charAt(j)){
		                count++;
		                break;
		            }
		        }
		    }
		    System.out.println(count);
		}
	}
}
