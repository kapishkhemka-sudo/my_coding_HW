package Loops.Worksheet_1;


/**
 * Write a description of class P4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P4
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the no.");
        int n=sc.nextInt();
        int c1=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            c1++;
        }
        int a1[]=new int[c1];
        for(int i=1,x=0;i<=n;i++)
        {
            if(n%i==0)
            {
                a1[x]=i;
                x++;
            }
        }
        System.out.print("Factors of "+n+" are ");
        for(int i=0;i<c1;i++)
        {
            System.out.print(a1[i]+" ");
        }
    }
}