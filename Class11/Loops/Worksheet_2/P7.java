package Loops.Worksheet_2;
import java.util.Scanner;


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
        System.out.println("\fEnter the name");
        String n=sc.nextLine(),str1="",str2="",str3="";
        n=n.trim();
        int a=n.length(),c=1;
        for(int i=0;i<a;i++)
        {
            char d=n.charAt(i);
            if(d==' ')
            {
                c++;
                continue;
            }
            if(c==1)
            {
                str1+=d;
            }
            else if(c==2)
            {
                str2+=d;
            }
            else
            {
                str3+=d;
            }
        }
        System.out.println(str3+" "+str1+" "+str2);
    }
}