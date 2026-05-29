package Loops.Worksheet_1;


/**
 * Write a description of class P1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P1
{
    public static void main()
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the value of n");
        int n=sc.nextInt();
        System.out.println("Press 1 to print first patter");
        System.out.println("Press 2 to print second patter");
        System.out.println("Press 3 to print third patter");
        System.out.println("Press 4 to print fourth patter");
        System.out.println("Press 5 to print fifth patter");
        System.out.println("Enter your choice");
        int ch=sc.nextInt();
        switch(ch)
        {
            case 1:
            for(int i=-1,c=0;c<=n;i-=2,c++)
            {
                if(c%2==0)
                {
                    System.out.print(Math.abs(i)+" ");
                }
                else
                {
                    System.out.print(i+" ");
                }
            }
            break;
            case 2:
            for(int i=2,c=1,f=1;f<=n;c+=2,i+=c,f++)
            {
                System.out.print(i+" ");
            }
            break;
            case 3:
            System.out.print(0+" "+1+" "+2+" ");
            for(int i=3,c=i,f=1;f<=n-3;c=i,i+=c,f++)
            {
                System.out.print(i+" ");
            }
            break;
            case 4:
            for(int i=0,c=1,f=1;f<=n;c+=2,i+=c,f++)
            {
                System.out.print(i+" ");
            }
            break;
            case 5:
            for(int i=1;i<=n;i++)
            {
                for(int j=1;j<=i;j++)
                {
                    System.out.print(j);
                }
                System.out.print(" ");
            }
            break;
            default:
            System.out.println("Invaid Input");
        }
    }
}