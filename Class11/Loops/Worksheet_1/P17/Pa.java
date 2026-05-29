package Loops.Worksheet_1.P17;
import java.util.*;


/**
 * Write a description of class Pa here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pa
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the value of n");
        int n=sc.nextInt(),s=0,c=0;
        double i;
        for(i=9,c=1;c<=n;i-=0.5,c++)
        {
            double d=i*1.0/0.5;
            if(d%2==0)
            {
                s+=i;
            }
            else
            {
                s+=((i+0.5)*10+9);
            }
        }
        System.out.println("Sum: "+s);
    }
}