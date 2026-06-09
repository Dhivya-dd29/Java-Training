import java.util.*;
public class Largest{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int max = 0;
        while(n>0)
         {
          int a = n%10;
          if(a > max)
        {
          max = a;
        }
          n = n / 10;
        
        }
    System.out.println(max);
    }
}