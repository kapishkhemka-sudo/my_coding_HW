package Loops.Worksheet_3;
import java.util.*;


/**
 * Write a description of class P2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P2
{
    Scanner sc=new Scanner (System.in);
    int n;
    String a;
    P2()
    {
        System.out.println("\fEnter the integer value");
        n=sc.nextInt();
        System.out.println("Enter the string value");
        a=sc.next();
    }
    void type()
    {
        System.out.println("Type: Integer");
        System.out.println("Value: "+n);
        System.out.println("Type: String");
        System.out.println("Value: "+a);
    }
    public static void main()
    {
        P2 ob=new P2();
        ob.type();
    }
}