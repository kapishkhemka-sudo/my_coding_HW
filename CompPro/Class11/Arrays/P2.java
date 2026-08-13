package Arrays;
import java.util.*;

/**
 * Write a description of class P1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P2
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter n");
        int n=sc.nextInt(),a[]=new int[n],m=0;
        for(int i=0;i<n;i++)
        {
            int d=sc.nextInt();
            a[i]=d;
            if(i==0)
            {
                m=d;
            }
            else
            {
                m=Math.max(m,d);
            }
        } 
        System.out.println("Entered Array");
        int p=a[0]-1;
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
            if(a[i]!=m)
                p=Math.max(p,a[i]);
        }
        if(p==a[0]-1)
            System.out.println("2nd highest element not exsist");
        else
        {
            System.out.println("highest element: "+m);
            System.out.println("2nd highest element: "+p);
        }
    }
}