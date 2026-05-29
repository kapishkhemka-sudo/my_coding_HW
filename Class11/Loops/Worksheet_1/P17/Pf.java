package Loops.Worksheet_1.P17;
import java.util.*;


/**
 * Write a description of class Pf here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Pf
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter value of n");
        int n=sc.nextInt();
        int s=0,p=1,c=1;
        for(int i=1;i<=n;i++)
        {
            if(i%2!=0)
            {
                s+=c;
                c++;
            }
            else
            {
                for(int j=1;j<=c;j++)
                {
                    p*=j;
                }
                s+=p;
                p=1;
            }
        }
        System.out.println("Sum: "+s);
    }
}