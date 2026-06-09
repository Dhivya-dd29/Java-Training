import java.util.*;
public class sumdigit{
    public static void main(String[]args)
    {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int sum = 0;
    while(n>0)
    {
       int digit = n%10;
        sum =  sum +digit;
        n = n/10;
        if(sum>9)
        {
            sum=
        }
    }

    System.out.println(sum);
    

    }
}