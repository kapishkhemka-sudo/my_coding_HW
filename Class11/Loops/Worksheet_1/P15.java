package Loops.Worksheet_1;
import java.util.*;


/**
 * Write a description of class P15 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P15
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the 1st number");
        int n=sc.nextInt();
        System.out.println("Enter the 2nd number");
        int m=sc.nextInt();
        int i=0,c=0;
        for(i=1;i<=n;i++)
        {
            if(n%i==0)
            c++;
        }
        if(c!=2)
        {
            System.out.println(n+ " is not a prime number");
            System.exit(0);
        }
        i=0;
        c=0;
        for(i=1;i<=m;i++)
        {
            if(m%i==0)
            c++;
        }
        if(c!=2)
        {
            System.out.println(m + " is not a prime number");
            System.exit(0);
        }
        if(Math.abs(m-n)==2)
        System.out.println(m+ " and "+n+" are twin prime numbers");
        else
        System.out.println(m+ " and "+n+" are not twin prime numbers");
    }
}