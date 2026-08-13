package Arrays;
import java.util.*;

/**
 * Write a description of class P1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P4
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter n");
        int n=sc.nextInt(),a[]=new int[n],m=0,m2=0;
        for(int i=0;i<n;i++)
        {
            int d=sc.nextInt();
            a[i]=d;
            if(i==0)
            {
                m=d;
                m2=d;
            }
            else
            {
                m=Math.max(m,d);
                m2=Math.min(m2,d);
            }
        } 
        System.out.println("Entered Array");
        int p=0,f=0;
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
            if(a[i]==m)
                p=i;
            else if(a[i]==m2)
                f=i;
        }
        if(p>f)
            System.out.println("Largest Difference: "+(a[p]-a[f]));
        else
        {
            System.out.println("Largest Difference: 0");
        }
    }
}