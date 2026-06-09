import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc = new Scanner(System.in);
	int t = sc.nextInt();
	while(t>0)
	{
	   int a = sc.nextInt();
	    int b = sc.nextInt();
	     float price = a * b;
	    if(a>1000)
	    {
	     price = price*0.9f;
	    }
	   System.out.printf("%.6f%n",price);
	   t--;
	}
     
	}
}
