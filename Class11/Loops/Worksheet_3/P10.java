package Loops.Worksheet_3;
import java.util.*;


/**
 * Write a description of class P10 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P10
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the length and breath");
        String l=sc.next();
        String b=sc.next();
        int a=Integer.parseInt(l);
        int c=Integer.parseInt(b);
        int ar=a*c;
        int p=2*(a+c);
        System.out.println("Area: "+ar);
        System.out.println("Perimetre: "+p);
    }
}