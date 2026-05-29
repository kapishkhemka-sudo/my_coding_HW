package Loops.Worksheet_1;
import java.util.*;


/**
 * Write a description of class P14 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P14
{
    public static void main() {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the 1st number");
        int n=sc.nextInt();
        System.out.println("Enter the 2nd number");
        int m=sc.nextInt();
        int a=Math.max(m,n),b=Math.min(m,n),i;
        for(i=1;;i++)
        {
            if((a*i)%b==0)
            {
                System.out.println("LCM of "+n+" and "+m+" is "+(a*i));
                System.exit(0);
            }
        }
    }
}