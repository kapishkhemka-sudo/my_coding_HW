package Loops.Worksheet_1;


/**
 * Write a description of class P8b here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P9b
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt();
        int co=n,c=0,a=0,m=0,c2=0;
        while(co!=0)
        {
            c++;
            co/=10;
        }
        co=n;
        for(int i=0;i<c;i++)
        {
            int d=co%10;
            if(d>0)
            {
                a=a*10+d;
            }
            co/=10;
        }
        co=a;
        c=0;
        while(co!=0)
        {
            c++;
            co/=10;
        }
        co=a;
        for(int i=1;i<=c;i++)
        {
            int d=co%10;
            m+=(d*Math.pow(10,c-i));
            co/=10;
        }
        System.out.println("New number: "+m);
    }
}