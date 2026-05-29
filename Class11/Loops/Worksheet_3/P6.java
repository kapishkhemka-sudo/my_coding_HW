package Loops.Worksheet_3;
import java.util.*;


/**
 * Write a description of class P6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P6
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the two no.s");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Sum: "+(a+b));
        System.out.println("Difference: "+(a-b));
        System.out.println("Product: "+(a*b));
        System.out.println("Division: "+(a*1.0/b));
    }
}