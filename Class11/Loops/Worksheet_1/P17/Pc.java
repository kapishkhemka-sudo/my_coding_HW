package Loops.Worksheet_1.P17;
import java.util.*;


/**
 * Write a description of class Pc here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pc
{
    public static void main()
    {
       Scanner sc=new Scanner (System.in);
       System.out.println("\fEnter value of n");
       int n=sc.nextInt(),s=0;
       for(int i=1;i<=n;i++)
       {
           if(i%2!=0)
           {
               s+=(i*2);
           }
           else
           {
               s-=(i*2);
           }
       }
       System.out.println("Sum: "+s);
    }
}