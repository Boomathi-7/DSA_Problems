/*
Given two strings of lowercase English letters, a and b,
perform the following operations:

1. Sum the lengths of a and b.

2. Determine if a is lexicographically larger than b
   (i.e., does a come after b in dictionary order?).
   Print "Yes" if a is larger, otherwise print "No".

3. Capitalize the first letter of both a and b
   and print them on a single line, separated by a space.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        String B=sc.next();
        System.out.println(A.length() + B.length());
        System.out.println(A.compareTo(B) > 0 ? "Yes" : "No");
        String capA = A.substring(0, 1).toUpperCase() + A.substring(1);
        String capB = B.substring(0, 1).toUpperCase() + B.substring(1);
        System.out.println(capA + " " + capB);
    }
}



