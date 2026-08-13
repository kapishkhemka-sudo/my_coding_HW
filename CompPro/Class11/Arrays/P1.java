package Arrays;
import java.util.*;

/**
 * Write a description of class P1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P1
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter n");
        int n=sc.nextInt(),a[]=new int[n],m=0;
        for(int i=0;i<n;i++)
        {
            int d=sc.nextInt();
            if(i==0)
            {
                a[i]=d;
            }
            else
            {
                a[i]=d;
                if(a[i-1]>d)
                {
                    for(int j=0;j<i;j++)
                    {
                       for(int k=0;k<i;k++)
                       {
                           if(a[k]>a[k+1])
                           {
                               int t=a[k];
                               a[k]=a[k+1];
                               a[k+1]=t;
                           }
                       }
                    }
                }
            }
            for(int j=0;j<=i;j++)
            {
                System.out.print(a[j]+" ");
            }
            System.out.println();
        }
    }
}