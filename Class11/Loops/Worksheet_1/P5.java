package Loops.Worksheet_1;


/**
 * Write a description of class P5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P5
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt();
        int s=0,copy=n;
        while(copy!=0)
        {
            s+=copy%10;
            copy/=10;
        }
        System.out.println("Sum of digits of "+n+" is "+s);
    }
}