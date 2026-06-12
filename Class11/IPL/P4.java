package IPL;
import java.util.*;

/**
 * Write a description of class P4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P4
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\f");
        int a[]=new int[15],s=0,c=0;
        for(int i=0;i<15;i++)
        {
            System.out.println("Enter the number of tickets sold in match "+(i+1));
            a[i]=sc.nextInt();
        }
        for(int i=0;i<15;i++)
        {
            s+=a[i];
        }
        System.out.println("Total number of tickets sold: "+s);
        double avg=s*1.0/15;
        for(int i=0;i<15;i++)
        {
            if(a[i]>avg)
            {
                c++;
                System.out.println("Match "+(i+1)+" had above average ticket sales");
            }
        }
        System.out.println("Total no. of matches were sales were above average: "+c);
        for(int i=0;i<14;i++)
        {
            for(int j=0;j<14;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j+1];
                    a[j+1]=a[j];
                    a[j]=t;
                }
            }
        }
        System.out.println("Maximum tickest sold in a single match: "+a[14]);
        System.out.println("Minimum tickest sold in a single match: "+a[0]);
        System.out.println("Average sales: "+(s*1.0/15));
        System.out.println("Total revenue earned: "+(s*1500));            
    }
}