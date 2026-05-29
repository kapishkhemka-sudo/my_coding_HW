package Loops.Worksheet_1;


/**
 * Write a description of class P10 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P10
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt();
        int co=n,c=0;
        while(co!=0)
        {
            c++;
            co/=10;
        }
        co=n;
        int a[]=new int[c];
        for(int i=0;i<c;i++)
        {
            a[i]=co%10;
            co/=10;
        }
        for(int i=0;i<c-1;i++)
        {
            for(int j=0;j<c-1;j++)
            {
                if(a[j+1]<a[j])
                {
                    int t=a[j+1];
                    a[j+1]=a[j];
                    a[j]=t;
                }
            }
        }
        int c2=1;
        for(int i=0;i<c;i++,c2=1)
        {
            for(int j=i+1;j<c;j++)
            {
                if(a[i]==a[j])
                {
                    c2++;
                }
                else
                {
                    break;
                }
            }
            System.out.println(a[i]+" has occured "+c2+" times in "+n);
            i+=c2-1;
        }
    }
}