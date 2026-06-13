package IPL;
import java.util.*;


/**
 * Write a description of class P15 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P15
{
       public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number of matches");
        int n=sc.nextInt(),s=0,c=0;
        double a[]=new double[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the winning margin"+(i+1));
            a[i]=sc.nextDouble();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("Winning margin in match "+(i+1)+" was "+a[i]);
            s+=a[i];
            if(a[i]>50)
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
        System.out.println("Largest win margin: "+a[9]);
        System.out.println("Smallest win margin: "+a[0]);
        System.out.println("Average win margin"+(s*1.0/n));
        System.out.println("Matches with a win margin of more than 50: "+c);
    }
}