package IPL;
import java.util.*;


/**
 * Write a description of class P13 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P13
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\f");
        int a[]=new int[10],s=0,c=0;
        for(int i=0;i<10;i++)
        {
            System.out.println("Enter the runs scored in powerplay in match "+(i+1));
            a[i]=sc.nextInt();
        }
        for(int i=9;i>=0;i--)
        {
            System.out.println("Runs scored in powerplay in match "+(10-i)+" is "+ a[i]);
            s+=a[i];
            if(a[i]>60)
            c++;
        }
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j+1];
                    a[j+1]=a[j];
                    a[j]=t;
                }
            }
        }
        System.out.println("Highest Score: "+a[9]);
        System.out.println("Lowest Score: "+a[0]);
        System.out.println("Average runs: "+(s*1.0/10));
        System.out.println("No. of matches were runs scored were more than 60: "+c);
    }
}