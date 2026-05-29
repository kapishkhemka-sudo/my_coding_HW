package Loops.Worksheet_1;


/**
 * Write a description of class P3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P3
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the first no.");
        int n=sc.nextInt();
        System.out.println("Enter the second no.");
        int m=sc.nextInt();
        int c1=0;
        for(int i=2;i<n;i++)
        {
            if(n%i==0)
            c1++;
        }
        int a1[]=new int[c1];
        for(int i=2,x=0;i<n;i++)
        {
            if(n%i==0)
            {
                a1[x]=i;
                x++;
            }
        }
        int c2=0;
        for(int i=2;i<n;i++)
        {
            if(m%i==0)
            c2++;
        }
        int a2[]=new int[c2];
        for(int i=2,x=0;i<n;i++)
        {
            if(m%i==0)
            {
                a2[x]=i;
                x++;
            }
        }
        int a[]=new int[c1+c2];
        for(int i=0;i<c1;i++)
        {
            a[i]=a1[i];
        }
        for(int i=c1;i<c1+c2;i++)
        {
            a[i]=a2[i-c1];
        }
        for(int i=0;i<c1+c2-1;i++)
        {
            for(int j=0;j<c1+c2-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            }
        }
        int d=0;
        for(int i=0;i<c1+c2-1;i++)
        {
            if(a[i]==a[i+1])
            d++;
        }
        if(d==0)
        {
            System.out.println(m+" and "+n+" are co prime no.s");
        }
        else
        {
            System.out.println(m+" and "+n+" are not co prime no.s");
        }
    }
}