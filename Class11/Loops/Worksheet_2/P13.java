package Loops.Worksheet_2;
import java.util.*;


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
        System.out.println("\fEnter the word");
        String a=sc.next();
        int n=a.length();
        for(int i=0;i<n;i++)
        {
            System.out.println("ASCII value of "+(a.charAt(i))+" is "+((int)a.charAt(i)));
        }
    }
}