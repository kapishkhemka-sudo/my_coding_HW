package IPL;
import java.util.*;


/**
 * Write a description of class P11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P11
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number of matches");
        int n=sc.nextInt(),a[]=new int[n],s=0;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the boundaries hit by the batsman in match "+(i+1));
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("Bounderies hit in match "+(i+1)+" are "+a[i]);
            s+=a[i];
        }
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j+1];
                    a[j+1]=a[j];
                    a[j]=t;
                }
            }
        }
        System.out.println("Total boundaries scored"+s);
        System.out.println("Most boundaries"+a[n-1]);
    }
}