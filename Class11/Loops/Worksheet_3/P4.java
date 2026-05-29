package Loops.Worksheet_3;
import java.util.*;


/**
 * Write a description of class P4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P4
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the name,marks and grade");
        String n=sc.nextLine();
        int m=sc.nextInt();
        char g=sc.next().charAt(0);
        System.out.println(n+"\t"+m+"\t"+g);
        System.out.println(n+"#"+m+"#"+g);
        System.out.println(n+"***"+m+"***"+g);
    }
}