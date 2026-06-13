package IPL;
import java.util.Scanner;


/**
 * Write a description of class P9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P9
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number of matches");
        int n=sc.nextInt(),a[]=new int[n],s=0,c=0;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the attendence in match "+(i+1));
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            System.out.println("Attendence in match "+(i+1)+" was "+a[i]);
            s+=a[i];
            if(a[i]>50000)
            c++;
        }
        for(int i=0;i<n-1;i++)
        {
            for(int j=0;j<n-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j+1];
                    a[j+1]=a[j];
                    a[j]=t;
                }
            }
        }
        System.out.println("Average attendence: "+(s/n));
        System.out.println("No. of matches were attendence was more than 50000: "+c);
        System.out.println("Highest attendence "+a[n-1]);
    }
}