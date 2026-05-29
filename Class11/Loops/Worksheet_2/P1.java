package Loops.Worksheet_2;
import java.util.*;


/**
 * Write a description of class P1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P1
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the characters");
        char a=sc.next().charAt(0);
        char b=sc.next().charAt(0);
        System.out.println("Sum: "+(a+b));
        System.out.println("Difference: "+Math.abs(a-b));
    }
    }
