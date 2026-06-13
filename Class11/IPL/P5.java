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
        String b[]=new String[10];
        int a[]=new int[10],c=0;
        System.out.println("\fEnter the team names");
        for(int i=0;i<10;i++)
        {
            b[i]=sc.next();
        }
        for(int i=0;i<10;i++)
        {
            System.out.println("Enter the points gained by team "+b[i]);
            a[i]=sc.nextInt();
            if(a[i]>=16)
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
                    String n=b[j];
                    b[j]=b[j+1];
                    b[j+1]=n;
                }
            }
        }
        System.out.println("The points table:-");
        for(int i=0;i<10;i++)
        {
            System.out.println("Team: "+b[i]+" Points: "+a[i]);
        }
        System.out.println(b[9]+" with "+ a[9]+ " points is the team with most points");
        System.out.println("No. of teams qualifying for playoffs: "+c);
    }
}