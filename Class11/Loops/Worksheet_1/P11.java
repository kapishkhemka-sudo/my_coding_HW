package Loops.Worksheet_1;
import java.util.*;

/**
 * Write a description of class P11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P11
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt(),i,a=1,b=0,f=0;
        for(;f<=n;)
        {
            f=a+b;
            
            if(f==n)
            {
              System.out.println(n+ "is a part of the fibonachi sequence");
              System.exit(0);
            }
            a=b;
            b=f;
            
        }
        System.out.println(n+ "is not a part of the fibonachi sequence");
    }
}