package Loops.Worksheet_1.P17;
import java.util.*;


/**
 * Write a description of class Pi here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pi
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter value of n");
        int n=sc.nextInt();
        int a=1,b=1;
        double s=0;
        for(int i=1;i<=n;i++)
        {
            s+=a*1.0/(b*b);
            a+=2;
            b++;;
        }
        System.out.println("Sum: "+s);
    }
}