package Loops.Worksheet_1;
import java.util.Scanner;


/**
 * Write a description of class P13 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P13
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt(),i,j,c;
        for(i=0;i<10;i++)
        {
            for(j=0,c=n;c!=0;c/=10)
            {
                if(c%10==i)
                j++;
            }
            if(j>1)
            {
                System.out.println(n+" is not a unique number");
                System.exit(0);
            }
        }
        System.out.println(n+" is a unique number");
    }
}