package Arrays;
import java.util.*;

/**
 * Write a description of class P1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P7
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
            else if(d>0)
            {
                m=Math.min(m,d);
                m2=Math.max(m2,d);
            }
        } 
        System.out.println("Entered Array");
        int c=m+1;
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(c==a[j])
                {
                    c++;
                }
            }
        }
        System.out.println("Smallest Missing Integer: "+c);
    }
}