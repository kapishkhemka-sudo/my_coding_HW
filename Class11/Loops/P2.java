package Loops;


/**
 * WAP to input a number and find number of digits and sum of digits.
Example:
Input: Enter any number: 3456
Output: Number of digits: 4
Output: Sum of digits: 18
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class P2
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("\fEnter the number");
        int n=sc.nextInt();
        int copy=n,c=0,s=0;
        /*while(copy!=0)
        {
            s+=copy%10;
            copy/=10;
            c++;
        }*/
        for(;copy!=0;)
        {
            s+=copy%10;
            copy/=10;
            c++;
        }
        System.out.println("Sum: "+s);
        System.out.println("No. of digits: "+c);
    }
}