package IPL;
import java.util.*;


/**
 * Write a description of class P5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P5
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\f");
        int a[]=new int[10];
        for(int i=0;i<10;i++)
        {
            System.out.println("Enter the points gained by team "+(i+1));
            a[i]=sc.nextInt();
        }
        int b[]=new int[10],p=0;
        for(int i=0;i<9;i++)
        {
            int m=i;
            for(int j=i+1;j<9;j++)
            {
                if(a[m]>a[m+1])
                {
                    m=j;
                }
            }
            int t=a[i];
            a[i]=a[m];
            a[m]=t;
            b[i]=m;
        }
        System.out.println("The points table:-");
        for(int i=0;i<10;i++)
        {
            System.out.println("Team: "+b[i]+" Points: "+a[i]);
        }
    }
}