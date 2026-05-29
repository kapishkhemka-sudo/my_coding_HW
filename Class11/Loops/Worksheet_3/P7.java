package Loops.Worksheet_3;
import java.util.*;


/**
 * Write a description of class P7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P7
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the two no.s");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Value: "+(a*1.0/b));
        System.out.println("Type: Double");
        System.out.println("Reason: Divsion between two integers can result in a non-integral value.Inorder to print the non-integral part it is necessary for the data typre to become double(by multiplying 1.0)");
    }
}