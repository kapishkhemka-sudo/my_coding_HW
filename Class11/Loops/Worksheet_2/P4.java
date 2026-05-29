package Loops.Worksheet_2;
import java.util.Scanner;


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
        System.out.println("\fEnter the word(s)");
        String a=sc.nextLine();
        int b=a.length();
        String r="";
        for(int i=0;i<b;i++)
        {
            char e=a.charAt(i);
            char d=Character.toUpperCase(e);
            if((d=='A')||(d=='E')||(d=='I')||(d=='O')||(d=='U'))
            {
                continue;
            }
            
            else
            {
                r+=e;
            }
        }
        System.out.println("New String: "+r);
    }
}