package Loops.Worksheet_2;
import java.util.*;


/**
 * Write a description of class P11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P11
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the sentence");
        String n=sc.nextLine();
        n=n.toUpperCase();
        int a=0,e=0,i=0,o=0,u=0;
        int p=n.length();
        for(int j=0;j<p;j++)
        {
            char d=n.charAt(j);
            if(d=='A')
            a++;
            else if(d=='E')
            e++;
            else if(d=='I')
            i++;
            else if(d=='O')
            o++;
            else if(d=='U')
            u++;
        }
        System.out.println("No. of times A has appeared: "+a);
        System.out.println("No. of times E has appeared: "+i);
        System.out.println("No. of times I has appeared: "+e);
        System.out.println("No. of times O has appeared: "+o);
        System.out.println("No. of times U has appeared: "+u);
    }
}