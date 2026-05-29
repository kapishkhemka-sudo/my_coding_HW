package Loops.Worksheet_2;
import java.util.*;


/**
 * Write a description of class P8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P8
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the sentence");
        String n=sc.nextLine();
        System.out.println("Enter the alphabet to be counted");
        char a=sc.next().charAt(0);
        int b=n.length(),c=0;
        for(int i=0;i<b;i++)
        {
            char d=n.charAt(i);
            d=Character.toUpperCase(d);
            char m=Character.toUpperCase(a);
            if(d==m)
            c++;
        }
        System.out.println("No. of times "+a+" has appeared in "+n+"  is "+c);
    }
}