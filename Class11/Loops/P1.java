package Loops;


/**
 * WAP to input two numbers and find out quotient and remainder without using arithmetic operators(*,/, %).
Input: Enter first number: 45
Enter second number: 7
Output:
Quotient: 6
Remainder: 3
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
      System.out.println("\fEnter the first number");
      int n=sc.nextInt();
      System.out.println("Enter the second number");
      int a=sc.nextInt();
      int copy,c=0;
      /*while(copy>a)
      {
          copy-=a;
          c++;
      }*/
      for(copy=n;copy>=a;copy-=a,c++);
      System.out.println("Quotient: "+c);
      System.out.println("Remainder: "+copy);
    }
}