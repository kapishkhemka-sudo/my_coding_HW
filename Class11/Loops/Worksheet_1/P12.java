package Loops.Worksheet_1;
import java.util.*;

/**
 * Write a description of class P12 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P12
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt();
        int i=0,c=0;
        for(i=1;i<=n;i++)
        {
            if(n%i==0)
            c++;
        }
        if(c!=2)
        {
            System.out.println(n+ " is not a twisted prime number");
            System.exit(0);
        }
        c=n;
        int r=0;
        while(c!=0)
        {
            r=(r*10)+(c%10);
            c/=10;
        }
        for(i=1,c=0;i<=n;i++)
        {
            if(r%i==0)
            c++;
        }
        if(c!=2)
        {
            System.out.println(n+ " is not a twisted prime number");
        }
        else
        {
            System.out.println(n+" is a twisted prime number");
        }
    }
}