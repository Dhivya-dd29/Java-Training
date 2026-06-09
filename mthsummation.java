import java.util.*;
public class mthsummation
{
    static int sum=0;
    static void summ(int n,int m)
    {   
        if(m==0) 
        {
            System.out.println(sum);
            return;
        }
        sum =0;   
        for(int i=1;i<=n;i++)
            sum=sum+i;
        summ(sum,m-1);
    }
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        summ(n,m);
    }
}