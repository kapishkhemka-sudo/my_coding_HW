package IPL;
import java.util.*;


/**
 * Write a description of class P7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P7
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number of matches");
        int n=sc.nextInt(),a[]=new int[n],s=0,c=0;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the wickets taken by the bowlers in match "+(i+1));
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            s+=a[i];
            if(a[i]>3)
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
        System.out.println("Total wickets taken"+s);
        System.out.println("Average wickets taken: "+(s*1.0/n));
        System.out.println("No. of matches were wickets taken were more than 3: "+c);
        System.out.println("Best Performance"+a[n-1]);
    }
}