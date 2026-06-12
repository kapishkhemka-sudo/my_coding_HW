package IPL;
import java.util.*;


/**
 * Write a description of class P3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P3
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number of matches");
        int n=sc.nextInt(),s=0,c=0;
        double a[]=new double[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the economy rate of the bowler in match "+(i+1));
            a[i]=sc.nextDouble();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("economy rate of the bowler in match "+(i+1)+" is "+ a[i]);
            s+=a[i];
            if(a[i]<7)
            c++;
        }
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    double t=a[j+1];
                    a[j+1]=a[j];
                    a[j]=t;
                }
            }
        }
        System.out.println("Average economy rate: "+(s*1.0/n));
        System.out.println("No. of matches were economy rate was less than 7: "+c);
        System.out.println("Best Performance"+a[n-1]);
        System.out.println("Worst Performance"+a[0]);
    }
}