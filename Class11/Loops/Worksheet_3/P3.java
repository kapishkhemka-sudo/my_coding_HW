package Loops.Worksheet_3;
import java.util.*;


/**
 * Write a description of class P3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P3
{
    Scanner sc=new Scanner (System.in);
    byte n;
    byte input()
    {
        System.out.println("\fEnter the number");
        n=sc.nextByte();
        return n;
    }
    public static void main()
    {
        P3 ob=new P3();
        int a=(int)ob.input();
        System.out.println("Square of the no. : "+(a*a));
    }
}