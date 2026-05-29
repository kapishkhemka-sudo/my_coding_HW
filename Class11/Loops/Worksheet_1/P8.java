package Loops.Worksheet_1;


/**
 * Write a description of class P8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P8
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the value of n");
        int n=sc.nextInt();
        double s=0;
        for(int i=1;i<=n;i++)
        {
            int p=1,d=0;
            for(int j=1;j<=i+1;j++)
            {
                p*=j;
                d+=j;
            }
            s+=d*1.0/p;
        }
        System.out.println("Sum: "+s);
    }
}