package Loops.Worksheet_1.P17;
import java.util.Scanner;


/**
 * Write a description of class Pb here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pb
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter value of n");
        int n=sc.nextInt();
        int a=1,b=0,s=0,f=0;
        for(int i=1;i<=n;i++)
        {
            f=a+b;
            a=b;
            b=f;
            s+=f;
        }
        System.out.println("Sum: "+s);
    }
}