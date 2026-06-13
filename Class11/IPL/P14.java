package IPL;
import java.util.*;


/**
 * Write a description of class P14 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class P14
{
     public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        String b[]=new String[10];
        int a[]=new int[10],s=0,c=0;
        System.out.println("\fEnter the player names");
        for(int i=0;i<10;i++)
        {
            b[i]=sc.next();
        }
        for(int i=0;i<10;i++)
        {
            System.out.println("Enter the runs scored by "+b[i]);
            a[i]=sc.nextInt();
            s+=a[i];   
        }
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                if(a[j]<a[j+1])
                {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                    String n=b[j];
                    b[j]=b[j+1];
                    b[j+1]=n;
                }
            }
        }
        System.out.println("The Orange Cap Leaderboard:-");
        for(int i=0;i<10;i++)
        {
            System.out.println("Player: "+b[i]+" Runs: "+a[i]+"Position: "+(i+1));
        }
        System.out.println("Orange Cap Winner: "+b[0]);
        double avg=s*1.0/10;
        System.out.println("Average Runs: "+avg);
        for(int i=0;i<10;i++)
        {
            if(a[i]>avg)
            {
                System.out.println(b[i]+ " has scored above average runs");
            }
        }
    }
}