package IPL;
import java.util.*;

/**
 * Write a description of class P2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P2
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number of matches");
        int n=sc.nextInt(),a[]=new int[n],s=0,c1=0,c2=0;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the runs scored by the batsman in match "+(i+1));
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("Runs scored by the batsman in match "+(i+1)+" is "+ a[i]);
            s+=a[i];
            if(a[i]>=100)
                c2++;
            else if(a[i]>=50)
                c1++;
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
        System.out.println("Total runs scored"+s);
        System.out.println("Average runs: "+(s*1.0/n));
        System.out.println("No. of matches were runs scored were more than 100: "+c2);
        System.out.println("No. of matches were runs scored were more than 50: "+c1);
        System.out.println("Best Performance"+a[n-1]);
    }
}