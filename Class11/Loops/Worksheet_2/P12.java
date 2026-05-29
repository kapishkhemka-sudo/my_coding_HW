package Loops.Worksheet_2;
import java.util.*;


/**
 * Write a description of class P12 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P12
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the sentence");
        String n=sc.nextLine();
        n=n.trim();
        n=n.toUpperCase();
        n=" ".concat(n);
        int a=n.length();
        String r="";
        for(int i=1; i<a;i++)
        {
            char d=n.charAt(i);
            if(n.charAt(i-1)==' ')
            {
                r+=d;
                continue;
            }
            else
            {
                r+=Character.toLowerCase(d);
            }
        }
        r=r.trim();
        System.out.println("New Sentence: "+r);
    }
}