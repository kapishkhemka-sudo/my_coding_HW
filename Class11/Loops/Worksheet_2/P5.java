package Loops.Worksheet_2;
import java.util.*;


/**
 * Write a description of class P5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P5
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the word(s)");
        String a=sc.nextLine();
        int b=a.length();
        int c=0;
        for(int i=0;i<b;i++)
        {
            char e=a.charAt(i);
            char d=Character.toUpperCase(e);
            if(Character.isLetter(d)==false)
            continue;
            if((d=='A')||(d=='E')||(d=='I')||(d=='O')||(d=='U'))
            {
                continue;
            }
            
            else
            {
                c++;
            }
        }
        System.out.println("No. of letters excluding vowels: "+c);
    }
}