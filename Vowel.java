import java.util.*;
public class Vowel {
    public static void main(String[]args)
    {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    String vow ="aeiouAEIOU";
    for(int i=0;i<s.length();i++)
    {
        char a = s.charAt(i);
        if(vow.contains(a+""))
        {
            s=s.replace(a+"","");
        }
    }
    System.out.println(s);
    }
}