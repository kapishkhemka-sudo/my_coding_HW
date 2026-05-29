package Loops.Worksheet_1.P17;
import java.util.*;


/**
 * Write a description of class Pg here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pg
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter value of n");
        int n=sc.nextInt();
        int s=0,p=1;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++)
            {
                p*=j;
            }
            s+=p;
            p=1;
        }
        System.out.println("Sum: "+s);
    }
}