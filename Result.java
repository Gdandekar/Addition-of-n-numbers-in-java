import java.lang.*;
import java.util.*;
class Result
{
	public static void main(String args[])
	{
		Scanner S=new Scanner(System.in);
		float n;
		System.out.println("enter value of n:");
		n=S.nextFloat();
		n=n*(n+1)/2;
		System.out.println("Result is :"+n);
	}
} 