package Arrays;
import java.util.*;

/**
 * Write a description of class P1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P5
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter n and k");
        int n=sc.nextInt(),a[]=new int[n],k=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            int d=sc.nextInt();
            a[i]=d;
        } 
        System.out.println("Entered Array");
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println();
        if(k>n)
        k-=n;
        for(int i=n-k;i<n;i++)
        System.out.print(a[i]+" ");
        for(int i=0;i<n-k;i++)
        System.out.print(a[i]+" ");
    }
}