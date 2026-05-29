package Loops.Worksheet_1.P17;
import java.util.*;


/**
 * Write a description of class Pe here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pe
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter value of n");
        int n=sc.nextInt();
        int s=0;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++)
            {
                s+=j;
            }
        }
        System.out.println("Sum: "+s);
    }
}