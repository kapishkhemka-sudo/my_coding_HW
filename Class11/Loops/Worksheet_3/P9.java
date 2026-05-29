package Loops.Worksheet_3;
import java.util.*;


/**
 * Write a description of class P9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P9
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt();
        String a="Number Entered is: ";
        String b=a.concat(Integer.toString(n));
        System.out.println(b);
    }
}