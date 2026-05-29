package Loops.Worksheet_1;
import java.util.*;


/**
 * Write a description of class P16 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P16
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt(),i=n,c=0;
        while(i!=0)
        {
            if(i%10==0)
            c++;
            i/=10;
        }
        if(c>0)
        {
            System.out.println(n+ " is a duck number");
        } 
        else
        {
            System.out.println(n+ " is not a duck number");
        }
    }
}