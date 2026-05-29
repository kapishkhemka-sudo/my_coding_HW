package Loops.Worksheet_2;
import java.util.*;


/**
 * Write a description of class P3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P3
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the alphabet");
        char a=sc.next().charAt(0);
        if(Character.isLetter(a))
        {
            System.out.println(a+" is a letter");
            if(Character.isLowerCase(a))
            {
                System.out.println(a+" is a lower case");
            }
            else
            {
                System.out.println(a+" is a upper case");
            }
        }
        else if(Character.isDigit(a))
         {
             System.out.println(a+" is a digit");
         }
         else
         {
             System.out.println(a+" is a special case character");
         }
    }
}