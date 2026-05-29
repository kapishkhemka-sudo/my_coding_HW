package Loops.Worksheet_1;


/**
 * Write a description of class P7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P7
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the value of n");
        int n=sc.nextInt(),so=0,se=0;
        if(n%2==0)
        {
            so=(n/2)*(1+(n-1))/2;
            se=(n/2)*(2+n)/2;
        }
        else
        {
            so=((n+1)/2)*(1+n)/2;
            se=((n-1)/2)*(2+(n-1))/2;
        }
        System.out.println("Sum of odd no.s: "+so);
        System.out.println("Sum of even no.s: "+se);
    }
}