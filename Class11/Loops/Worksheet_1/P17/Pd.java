package Loops.Worksheet_1.P17;
import java.util.*;


/**
 * Write a description of class Pd here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pd
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter value of n");
        int n=sc.nextInt(),a=1,b=2,p=1,s=0,i;
        for(i=1;i<=n;i++)
        {
            p=a*b;
            s+=p;
            a++;
            b++;
        }
        System.out.println("Sum: "+s);
    }
}