package Loops.Worksheet_2;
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
        System.out.println("\fEnter the word(s)");
        String a=sc.nextLine();
        a=a.trim();
        a=" ".concat(a);
        int b=a.length();
        System.out.println("Initials: ");
        for(int i=0;i<b;i++)
        {
            char d=a.charAt(i);
            if(d==' ')
            {
                System.out.print(a.charAt(i+1)+" ");
            }
        }
    }
}