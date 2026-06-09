import java.util.*;
public class Arraypal{
    public static void main(String[]args)
    {
        int arr[]={1,2,2,2,2};
        boolean pal = true;
        for(int i=0;i<arr.length/2;i++)
        {
             if(arr[i]!=arr[arr.length-i-1])
             {
                pal = false;
             }
            
        }
         System.out.println(pal);
    }
} 