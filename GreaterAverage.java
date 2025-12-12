/*
Problem Statement => You are given A,B, and C.
  Determine whether the average of A and B is strictly greater than C or not?
  Note: Average of A and B is defined as (A + B / 2).
        For example average of % and 9 is 7, average of 5 and 8 is 6.5.

  Input Format :
        - The first line of the input will contain a single integer T, denoting 
          the number of test cases.
        - Each test case consist of 3 integrs A , B C.
  Output Format
        - For each test case, output YES if average of A and B is strictly 
          greater than C, No otherwisw.
        - You may print each character of the string in uppercase or lowercase 
          (for example YeS, yES, yes and YES) will all be treated as identical).
  Constraints:
  - 1 <= T <= 1000
  - 1 <= A,B,C <= 10
  */
import java.util.*;
import java.lang.*;
import java.io.*;

class GreaterAverage
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		while(T --> 0){
		    double a = sc.nextInt();
		    double b = sc.nextInt();
		    double c = sc.nextInt();
		    double result = 0.5*(a+b);
		    if(result > c){
		       System.out.println("Yes");
		    }
		    else{
		        System.out.println("No");
		    }
		}
		

	}
}


