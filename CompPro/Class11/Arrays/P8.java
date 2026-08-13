package Arrays;

import java.util.*;
/**
 * Write a description of class P8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P8
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter n");
        int n=sc.nextInt(),a[]=new int [n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.println("Entered Array");
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println("\nLeader Elements");
        int c=0;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(a[i]>a[j])
                {
                    c++;
                }
            }
            if(c==n-i-1)
            System.out.println(a[i]);
            c=0;
        }
    }
}