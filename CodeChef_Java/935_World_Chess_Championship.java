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
		    int x = scan.nextInt();
		    scan.nextLine();
		    String s = scan.nextLine();
		    int carlson = 0;
		    int chef = 0;
		    for (int i = 0; i < s.length(); i++){
		        if (s.charAt(i) == 'C'){
		            carlson++;
		        }
		        else if (s.charAt(i) == 'N'){
		            chef++;
		        }
		        else{
		            carlson++;
		            chef++;
		        }
		    }
		    if (carlson > chef){
		        System.out.println(60*x);
		    }
		    else if (carlson == chef){
		        System.out.println(55*x);
		    }
		    else{
		        System.out.println(40*x);
		    }
		}
	}
}
