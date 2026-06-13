package IPL;
import java.util.*;


/**
 * Write a description of class P8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P8
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number of matches");
        int n=sc.nextInt();
        double a[]=new double[n];
        int c=0;
        System.out.println("Enter the team names");
        String b[]=new String[10];
        for(int i=0;i<10;i++)
        {
            b[i]=sc.next();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the NRR of team "+(i+1));
            a[i]=sc.nextDouble();
            if(a[i]>0)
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
                    String p=b[j];
                    b[j]=b[j+1];
                    b[j+1]=p;
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("Team "+b[i]+" has NRR "+a[i]);
        }
        System.out.println("Team "+b[9]+" has the highest NRR which is "+a[9]);
        System.out.println("Team "+b[0]+" has the highest NRR which is "+a[0]);
        System.out.println("No. of teams with positive NRR are "+c);
    }
}