package Loops.Worksheet_2;
import java.util.Scanner;


/**
 * Write a description of class P2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P2
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the alphabet");
        char a=sc.next().charAt(0);
        int b=(int)a;
        char d=(char)(b+1);
        System.out.println(d+" follows "+a);
    }
}