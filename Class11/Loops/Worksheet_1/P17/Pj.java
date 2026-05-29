package Loops.Worksheet_1.P17;
import java.util.Scanner;


/**
 * Write a description of class Pj here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pj
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter value of n");
        int n=sc.nextInt();
        double s=0,a=2,b=3;
        for(int i=1;i<=n;i++)
        {
            if(i%2==1)
            {
                s+=a*1.0/b;
            }
            else
            {
                s-=a*1.0/b;
            }
            a+=2;
            b+=2;
        }
        System.out.println("Sum: "+s);
    }
}