package IPL;
import java.util.*;


/**
 * Write a description of class P12 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P12
{
        public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number of seasons");
        int n=sc.nextInt(),a[]=new int[n],s=0,c=0;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the no. of matches won by the captain in season"+(i+1));
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("no. of matches won by the captain in season "+(i+1)+" are "+a[i]);
            s+=a[i];
            if(a[i]>8)
            c++;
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
        System.out.println("Max wins: "+a[9]);
        System.out.println("Total wins"+s);
        System.out.println("Seasons with more than 8 matches won: "+c);
    }
}