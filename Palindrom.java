import java.util.*;
public class Palindrom{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = n;
        int digit,reverse=0;
      while(n>0)
      {
        digit = n%10;
        reverse = reverse*10 + digit;
        n = n / 10;
      }
    if (reverse == a)
    {
      System.out.println("true");
    }
    else{
        System.out.println("false");
    }
   
    }
}