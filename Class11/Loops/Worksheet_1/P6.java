package Loops.Worksheet_1;


/**
 * Write a description of class P6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P6
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the list");
        int sn=0,pe=0,po=0;
        for(;;)
        {
            int d=sc.nextInt();
            if(d<0)
            {
                sn+=d;
            }
            else if(d==0)
            {
                break;
            }
            else if(d%2==0)
            {
                pe+=d;
            }
            else
            {
                po+=d;
            }
        }
        System.out.println("Sum of negative numbers: "+sn);
        System.out.println("Sum of positive odd numbers: "+po);
        System.out.println("Sum of positive even numbers: "+pe);
    }
}