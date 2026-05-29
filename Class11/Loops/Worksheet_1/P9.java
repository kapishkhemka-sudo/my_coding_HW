package Loops.Worksheet_1;


/**
 * Write a description of class P9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P9
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        String n=sc.next();
        int a=n.length();
        String m="";
        for(int i=0;i<a;i++)
        {
            char d=n.charAt(i);
            if(d!='0')
            m+=d;
        }
        System.out.println("New number: "+m);
    }
}