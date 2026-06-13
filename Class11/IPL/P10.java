package IPL;
import java.util.*;


/**
 * Write a description of class P10 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P10
{
     public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        int a[]=new int[10],s=0,c=0;
        System.out.println("\f");
        for(int i=0;i<10;i++)
        {
            System.out.println("Enter the fanatsy points for match "+(i+1));
            a[i]=sc.nextInt();
            s+=a[i];
            if(a[i]>=100)
            {
                c++;
            }
        }
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(a[j]<a[j+1])
                {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            }
        }
        System.out.println("The fantasy points table:-");
        for(int i=0;i<10;i++)
        {
            System.out.println(" Points: "+a[i]);
        }
        System.out.println("Highest Points: "+a[0]);
        System.out.println("Lowest Points: "+a[9]);
        System.out.println("Total Points: "+s);
        System.out.println("Average Points: "+(s*1.0/10));
    }
}