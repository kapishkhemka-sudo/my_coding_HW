package Loops.Worksheet_2;
import java.util.*;


/**
 * Write a description of class P10 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P10
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the sentence");
        String n=sc.nextLine();
        n=n.trim();
        int c1=0;
        int a=n.length();
        for(int i=0;i<a;i++)
        {
            char d=n.charAt(i);
            if(d==' ')
            {
                c1++;
            }
        }
        String p[]=new String[c1];
        int c3=0;
        String r="";
        for(int i=0;i<a;i++)
        {
            char d=n.charAt(i);
            if(d==' ')
            {
                p[c3]=r;
                c3++;
                r="";
            }
            r+=d;
        }
        int m[]=new int[c1], q[]= new int[c1];
        for(int i=0;i<c1;i++)
        {
            m[i]=p[i].length();
            q[i]=m[i];
        }
        for(int i=0;i<c1-1;i++)
        {
            for (int j=0;j<c1-1;j++)
            {
                if(q[j]>q[j+1])
                {
                    int t=q[j];
                    q[j]=q[j+1];
                    q[j+1]=t;
                }
            }
        }
        int s=0;
        for(int i=0;i<c1;i++)
        {
            if(q[c1-1]==m[i])
            s=i;
        }
        System.out.println("Longest Word: "+p[s]);
        System.out.println("Length of Longest Word: "+q[c1-1]);
    }
}